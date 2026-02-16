package com.tpv.util;

import com.itextpdf.html2pdf.HtmlConverter;
import com.tpv.model.*;
import java.io.*;
import java.text.DecimalFormat;

/**
 * Clase para generar facturas en PDF
 */
public class PDFGenerator {
    private static final DecimalFormat df = new DecimalFormat("#,##0.00");
    
    public static void generarFactura(Venta venta, String rutaSalida) {
        try {
            String html = generarHTMLFactura(venta);
            
            // Crear archivo temporal HTML
            File tempFile = File.createTempFile("factura_", ".html");
            try (FileWriter writer = new FileWriter(tempFile)) {
                writer.write(html);
            }
            
            // Convertir HTML a PDF
            try (FileInputStream htmlStream = new FileInputStream(tempFile);
                 FileOutputStream pdfStream = new FileOutputStream(rutaSalida)) {
                HtmlConverter.convertToPdf(htmlStream, pdfStream);
            }
            
            // Eliminar archivo temporal
            tempFile.delete();
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    private static String generarHTMLFactura(Venta venta) {
        StringBuilder html = new StringBuilder();
        
        html.append("<!DOCTYPE html>\n");
        html.append("<html lang=\"es\">\n");
        html.append("<head>\n");
        html.append("    <meta charset=\"UTF-8\">\n");
        html.append("    <title>Factura #").append(venta.getId()).append("</title>\n");
        html.append("    <style>\n");
        html.append("        body { font-family: Arial, sans-serif; margin: 40px; }\n");
        html.append("        .header { text-align: center; border-bottom: 3px solid #2563eb; padding-bottom: 20px; margin-bottom: 30px; }\n");
        html.append("        .header h1 { color: #2563eb; margin: 0; font-size: 32px; }\n");
        html.append("        .header p { margin: 5px 0; color: #666; }\n");
        html.append("        .info { display: flex; justify-content: space-between; margin-bottom: 30px; }\n");
        html.append("        .info div { width: 48%; }\n");
        html.append("        .info h3 { color: #2563eb; margin-bottom: 10px; font-size: 16px; }\n");
        html.append("        .info p { margin: 5px 0; color: #333; }\n");
        html.append("        table { width: 100%; border-collapse: collapse; margin-bottom: 30px; }\n");
        html.append("        th { background-color: #2563eb; color: white; padding: 12px; text-align: left; font-weight: 600; }\n");
        html.append("        td { padding: 10px; border-bottom: 1px solid #e5e7eb; }\n");
        html.append("        tr:hover { background-color: #f9fafb; }\n");
        html.append("        .text-right { text-align: right; }\n");
        html.append("        .text-center { text-align: center; }\n");
        html.append("        .totales { float: right; width: 300px; }\n");
        html.append("        .totales table { margin-bottom: 0; }\n");
        html.append("        .totales .subtotal { color: #666; font-size: 14px; }\n");
        html.append("        .totales .iva { color: #666; font-size: 14px; }\n");
        html.append("        .totales .total { background-color: #10b981; color: white; font-size: 18px; font-weight: bold; }\n");
        html.append("        .footer { clear: both; text-align: center; margin-top: 50px; padding-top: 20px; border-top: 2px solid #e5e7eb; color: #666; }\n");
        html.append("    </style>\n");
        html.append("</head>\n");
        html.append("<body>\n");
        
        // Encabezado
        html.append("    <div class=\"header\">\n");
        html.append("        <h1>TPV PROFESIONAL</h1>\n");
        html.append("        <p>Terminal Punto de Venta</p>\n");
        html.append("        <p>CIF: B-12345678 | Tel: 900 123 456</p>\n");
        html.append("    </div>\n");
        
        // Información de factura
        html.append("    <div class=\"info\">\n");
        html.append("        <div>\n");
        html.append("            <h3>Información de Factura</h3>\n");
        html.append("            <p><strong>Número de Factura:</strong> ").append(venta.getId()).append("</p>\n");
        html.append("            <p><strong>Fecha:</strong> ").append(venta.getFechaFormateada()).append("</p>\n");
        html.append("        </div>\n");
        html.append("        <div>\n");
        html.append("            <h3>Datos del Establecimiento</h3>\n");
        html.append("            <p>TPV Profesional S.L.</p>\n");
        html.append("            <p>Calle Principal, 123</p>\n");
        html.append("            <p>28001 Madrid, España</p>\n");
        html.append("        </div>\n");
        html.append("    </div>\n");
        
        // Tabla de productos
        html.append("    <table>\n");
        html.append("        <thead>\n");
        html.append("            <tr>\n");
        html.append("                <th class=\"text-center\">Cant.</th>\n");
        html.append("                <th>Producto</th>\n");
        html.append("                <th class=\"text-right\">Precio Unit.</th>\n");
        html.append("                <th class=\"text-right\">Total</th>\n");
        html.append("            </tr>\n");
        html.append("        </thead>\n");
        html.append("        <tbody>\n");
        
        for (ItemCarrito item : venta.getItems()) {
            html.append("            <tr>\n");
            html.append("                <td class=\"text-center\">").append(item.getCantidad()).append("</td>\n");
            html.append("                <td>").append(item.getProducto().getNombre()).append("</td>\n");
            html.append("                <td class=\"text-right\">").append(df.format(item.getProducto().getPrecio())).append(" €</td>\n");
            html.append("                <td class=\"text-right\">").append(df.format(item.getTotal())).append(" €</td>\n");
            html.append("            </tr>\n");
        }
        
        html.append("        </tbody>\n");
        html.append("    </table>\n");
        
        // Totales
        html.append("    <div class=\"totales\">\n");
        html.append("        <table>\n");
        html.append("            <tr class=\"subtotal\">\n");
        html.append("                <td>Subtotal:</td>\n");
        html.append("                <td class=\"text-right\">").append(df.format(venta.getSubtotal())).append(" €</td>\n");
        html.append("            </tr>\n");
        html.append("            <tr class=\"iva\">\n");
        html.append("                <td>IVA (21%):</td>\n");
        html.append("                <td class=\"text-right\">").append(df.format(venta.getIva())).append(" €</td>\n");
        html.append("            </tr>\n");
        html.append("            <tr class=\"total\">\n");
        html.append("                <td><strong>TOTAL:</strong></td>\n");
        html.append("                <td class=\"text-right\"><strong>").append(df.format(venta.getTotal())).append(" €</strong></td>\n");
        html.append("            </tr>\n");
        html.append("        </table>\n");
        html.append("    </div>\n");
        
        // Footer
        html.append("    <div class=\"footer\">\n");
        html.append("        <p>Gracias por su compra</p>\n");
        html.append("        <p style=\"font-size: 12px;\">Factura generada automáticamente por TPV Profesional</p>\n");
        html.append("    </div>\n");
        
        html.append("</body>\n");
        html.append("</html>");
        
        return html.toString();
    }
}
