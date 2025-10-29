package com.kizzes.cajero.controller;

import org.springframework.core.io.FileSystemResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.File;

@RestController
@RequestMapping("/facturas")
@CrossOrigin(origins = "http://localhost:5500")
public class FacturaController {

    @GetMapping("/{fileName}")
    public ResponseEntity<FileSystemResource> descargarFactura(@PathVariable String fileName) {
        String fullPath = "C:/facturas/" + fileName;
        File file = new File(fullPath);

        System.out.println("📂 Buscando factura en: " + fullPath); // 👈 Log en consola

        if (!file.exists()) {
            System.out.println("❌ No se encontró el archivo: " + fullPath);
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=" + file.getName())
                .contentType(MediaType.APPLICATION_PDF)
                .body(new FileSystemResource(file));
    }
}
