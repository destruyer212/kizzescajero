package com.kizzes.cajero.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class CajeroController {

    // Mapeo de la URL /cajero
    @GetMapping("/cajero")
    public String mostrarCajero() {
        return "cajero"; // Esto buscará el archivo cajero.html en src/main/resources/templates/
    }
}
