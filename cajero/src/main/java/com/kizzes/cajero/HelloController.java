package com.kizzes.cajero;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/")
    public String home() {
        return "¡Hola Carlos! 🚀 Tu proyecto Spring Boot ya está vivo.";
    }
}
