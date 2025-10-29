package com.kizzes.cajero.repository;

import com.kizzes.cajero.model.DetalleVenta;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DetalleVentaRepository extends JpaRepository<DetalleVenta, Long> {
    // Puedes agregar métodos personalizados si es necesario
}
