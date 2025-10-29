package com.kizzes.cajero.service;

import com.kizzes.cajero.model.DetalleVenta;
import com.kizzes.cajero.model.Venta;
import com.lowagie.text.*;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.format.DateTimeFormatter;

public class PDFGenerator {

    public static String generatePDF(Venta venta) {
        Document document = new Document();
        String folderPath = "facturas";
        String pdfPath = folderPath + "/factura_" + venta.getId() + ".pdf";

        try {
            File folder = new File(folderPath);
            if (!folder.exists() && !folder.mkdirs()) {
                throw new IOException("No se pudo crear la carpeta: " + folderPath);
            }

            PdfWriter.getInstance(document, new FileOutputStream(pdfPath));
            document.open();

            // --- Encabezado ---
            Paragraph empresa = new Paragraph("KIZZEZ", new Font(Font.HELVETICA, 18, Font.BOLD));
            empresa.setAlignment(Element.ALIGN_CENTER);
            document.add(empresa);

            Paragraph direccion = new Paragraph("Av. Principal 123, Los Olivos - Lima\n\n");
            direccion.setAlignment(Element.ALIGN_CENTER);
            document.add(direccion);

            // Fecha y hora
            String fechaHora = venta.getFecha().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
            document.add(new Paragraph("Fecha y hora: " + fechaHora));
            document.add(
                    new Paragraph("Cliente: " + (venta.getNombreCliente() == null ? "-" : venta.getNombreCliente())));
            document.add(new Paragraph("DNI/RUC: " + (venta.getDni() == null ? "-" : venta.getDni())));
            document.add(
                    new Paragraph("Método de pago: " + (venta.getMetodoPago() == null ? "-" : venta.getMetodoPago())));
            document.add(new Paragraph("\n"));

            // --- Tabla de productos ---
            PdfPTable table = new PdfPTable(4);
            table.setWidthPercentage(100);
            table.addCell("Cant");
            table.addCell("Producto");
            table.addCell("P.U.");
            table.addCell("Importe");

            double subtotal = 0.0;

            for (DetalleVenta det : venta.getDetalles()) {
                table.addCell(String.valueOf(det.getCantidad()));
                table.addCell(det.getProducto().getNombre());
                table.addCell(String.format("S/ %.2f", det.getPrecioUnitario()));
                table.addCell(String.format("S/ %.2f", det.getTotal()));
                subtotal += det.getTotal().doubleValue();
            }

            document.add(table);
            document.add(new Paragraph("\n"));

            // --- Totales ---
            double igv = subtotal * 0.18;
            double total = subtotal + igv;

            document.add(new Paragraph(String.format("Subtotal: S/ %.2f", subtotal)));
            document.add(new Paragraph(String.format("IGV (18%%): S/ %.2f", igv)));
            document.add(new Paragraph(String.format("TOTAL: S/ %.2f", total)));

            document.add(new Paragraph("\nGracias por su compra. Vuelva pronto a KIZZEZ."));

            document.close();
        } catch (DocumentException | IOException e) {
            throw new RuntimeException("Error al generar PDF", e);
        }

        return pdfPath;
    }
}
