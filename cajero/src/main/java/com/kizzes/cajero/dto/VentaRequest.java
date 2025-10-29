package com.kizzes.cajero.dto;

import java.math.BigDecimal;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonProperty;

public class VentaRequest {

    @JsonProperty("nombreCliente")
    private String nombreCliente;

    @JsonProperty("dni")
    private String dni;

    @JsonProperty("metodoPago")
    private String metodoPago;

    @JsonProperty("total")
    private BigDecimal total;

    @JsonProperty("detalles")
    private List<DetalleRequest> detalles;

    // Constructor vacío necesario para Jackson
    public VentaRequest() {
    }

    // Constructor con parámetros
    public VentaRequest(String nombreCliente, String dni, String metodoPago, BigDecimal total,
            List<DetalleRequest> detalles) {
        this.nombreCliente = nombreCliente;
        this.dni = dni;
        this.metodoPago = metodoPago;
        this.total = total;
        this.detalles = detalles;
    }

    // ===================== GETTERS & SETTERS =====================
    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getMetodoPago() {
        return metodoPago;
    }

    public void setMetodoPago(String metodoPago) {
        this.metodoPago = metodoPago;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }

    public List<DetalleRequest> getDetalles() {
        return detalles;
    }

    public void setDetalles(List<DetalleRequest> detalles) {
        this.detalles = detalles;
    }

    // ===================== CLASE INTERNA DetalleRequest =====================
    public static class DetalleRequest {

        @JsonProperty("producto")
        private ProductoRequest producto;

        @JsonProperty("cantidad")
        private int cantidad;

        @JsonProperty("precioUnitario")
        private BigDecimal precioUnitario;

        @JsonProperty("total")
        private BigDecimal total;

        // Constructor vacío
        public DetalleRequest() {
        }

        // Constructor con parámetros
        public DetalleRequest(ProductoRequest producto, int cantidad, BigDecimal precioUnitario, BigDecimal total) {
            this.producto = producto;
            this.cantidad = cantidad;
            this.precioUnitario = precioUnitario;
            this.total = total;
        }

        // Getters y setters
        public ProductoRequest getProducto() {
            return producto;
        }

        public void setProducto(ProductoRequest producto) {
            this.producto = producto;
        }

        public int getCantidad() {
            return cantidad;
        }

        public void setCantidad(int cantidad) {
            this.cantidad = cantidad;
        }

        public BigDecimal getPrecioUnitario() {
            return precioUnitario;
        }

        public void setPrecioUnitario(BigDecimal precioUnitario) {
            this.precioUnitario = precioUnitario;
        }

        public BigDecimal getTotal() {
            return total;
        }

        public void setTotal(BigDecimal total) {
            this.total = total;
        }

        // ===================== CLASE INTERNA ProductoRequest =====================
        public static class ProductoRequest {

            @JsonProperty("id")
            private Long id;

            // Constructor vacío
            public ProductoRequest() {
            }

            // Constructor con parámetros
            public ProductoRequest(Long id) {
                this.id = id;
            }

            // Getter y setter
            public Long getId() {
                return id;
            }

            public void setId(Long id) {
                this.id = id;
            }
        }
    }
}
