package com.kizzes.cajero.service;

import com.kizzes.cajero.dto.VentaRequest;
import com.kizzes.cajero.model.DetalleVenta;
import com.kizzes.cajero.model.Producto;
import com.kizzes.cajero.model.Venta;
import com.kizzes.cajero.repository.ProductoRepository;
import com.kizzes.cajero.repository.VentaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class VentaService {

    private final VentaRepository ventaRepo;
    private final ProductoRepository productoRepo;

    public VentaService(VentaRepository ventaRepo, ProductoRepository productoRepo) {
        this.ventaRepo = ventaRepo;
        this.productoRepo = productoRepo;
    }

    @Transactional
    public Venta registrarVenta(VentaRequest request) {
        // Crear venta
        Venta venta = new Venta();
        venta.setNombreCliente(request.getNombreCliente());
        venta.setDni(request.getDni());
        venta.setMetodoPago(request.getMetodoPago());
        venta.setTotal(request.getTotal());

        // Mapear detalles desde el request
        List<DetalleVenta> detalles = request.getDetalles().stream().map(det -> {
            DetalleVenta d = new DetalleVenta();
            d.setCantidad(det.getCantidad());
            d.setPrecioUnitario(det.getPrecioUnitario());
            d.setTotal(det.getTotal());

            // Buscar producto en la BD
            Producto prod = productoRepo.findById(det.getProducto().getId())
                    .orElseThrow(() -> new RuntimeException(
                            "❌ Producto no encontrado con ID: " + det.getProducto().getId()));

            d.setProducto(prod);
            d.setVenta(venta);

            return d;
        }).collect(Collectors.toList());

        // Asociar detalles a la venta
        venta.setDetalles(detalles);

        // Guardar la venta con sus detalles (gracias al cascade = CascadeType.ALL en la
        // entidad)
        return ventaRepo.save(venta);
    }

    @Transactional
    public Venta actualizarVenta(Venta venta) {
        return ventaRepo.save(venta);
    }
}
