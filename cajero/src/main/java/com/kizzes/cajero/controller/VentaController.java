package com.kizzes.cajero.controller;

import com.kizzes.cajero.dto.DetalleResponse;
import com.kizzes.cajero.dto.VentaRequest;
import com.kizzes.cajero.dto.VentaResponse;
import com.kizzes.cajero.model.Venta;
import com.kizzes.cajero.service.PDFGenerator;
import com.kizzes.cajero.service.VentaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/ventas")
@CrossOrigin(origins = "http://localhost:5500")
public class VentaController {

    private final VentaService ventaService;

    public VentaController(VentaService ventaService) {
        this.ventaService = ventaService;
    }

    @PostMapping
    public ResponseEntity<VentaResponse> registrarVenta(@RequestBody VentaRequest request) {
        // 1. Registrar venta en BD
        Venta venta = ventaService.registrarVenta(request);

        // 2. Generar PDF
        String pdfPath = PDFGenerator.generatePDF(venta);
        venta.setPdfUrl(pdfPath);

        // 3. Guardar PDF url en BD
        ventaService.actualizarVenta(venta);

        // 4. Mapear detalles a DTOs
        var detallesDto = venta.getDetalles().stream().map(det -> new DetalleResponse(
                det.getId(),
                det.getCantidad(),
                det.getPrecioUnitario().doubleValue(),
                det.getTotal().doubleValue(),
                det.getProducto().getNombre())).collect(Collectors.toList());

        // 5. Crear respuesta limpia
        VentaResponse response = new VentaResponse(
                "Venta registrada correctamente",
                venta.getId(),
                venta.getPdfUrl(),
                detallesDto);

        return ResponseEntity.ok(response);
    }
}
