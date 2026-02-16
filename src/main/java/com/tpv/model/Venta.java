package com.tpv.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase que representa una venta completada
 */
public class Venta {
    private int id;
    private LocalDateTime fecha;
    private List<ItemCarrito> items;
    private double subtotal;
    private double iva;
    private double total;
    
    public Venta() {
        this.items = new ArrayList<>();
        this.fecha = LocalDateTime.now();
    }
    
    public Venta(int id, List<ItemCarrito> items) {
        this.id = id;
        this.fecha = LocalDateTime.now();
        this.items = new ArrayList<>(items);
        calcularTotales();
    }
    
    public void calcularTotales() {
        this.subtotal = items.stream()
                .mapToDouble(ItemCarrito::getTotal)
                .sum();
        this.iva = subtotal * 0.21; // IVA del 21%
        this.total = subtotal + iva;
    }
    
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public LocalDateTime getFecha() {
        return fecha;
    }
    
    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }
    
    public List<ItemCarrito> getItems() {
        return items;
    }
    
    public void setItems(List<ItemCarrito> items) {
        this.items = items;
        calcularTotales();
    }
    
    public double getSubtotal() {
        return subtotal;
    }
    
    public double getIva() {
        return iva;
    }
    
    public double getTotal() {
        return total;
    }
    
    public String getFechaFormateada() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        return fecha.format(formatter);
    }
}
