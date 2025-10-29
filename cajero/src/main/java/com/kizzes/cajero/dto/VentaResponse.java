package com.kizzes.cajero.dto;

import java.util.List;

public class VentaResponse {

    private String mensaje;
    private Long ventaId;
    private String pdfUrl;
    private List<DetalleResponse> detalles;

    // Constructor vacío
    public VentaResponse() {
    }

    // Constructor con parámetros
    public VentaResponse(String mensaje, Long ventaId, String pdfUrl, List<DetalleResponse> detalles) {
        this.mensaje = mensaje;
        this.ventaId = ventaId;
        this.pdfUrl = pdfUrl;
        this.detalles = detalles;
    }

    // Getters y Setters
    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public Long getVentaId() {
        return ventaId;
    }

    public void setVentaId(Long ventaId) {
        this.ventaId = ventaId;
    }

    public String getPdfUrl() {
        return pdfUrl;
    }

    public void setPdfUrl(String pdfUrl) {
        this.pdfUrl = pdfUrl;
    }

    public List<DetalleResponse> getDetalles() {
        return detalles;
    }

    public void setDetalles(List<DetalleResponse> detalles) {
        this.detalles = detalles;
    }
}
