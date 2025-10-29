package com.kizzes.cajero.repository;

import com.kizzes.cajero.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoRepository extends JpaRepository<Producto, Long> {
}
