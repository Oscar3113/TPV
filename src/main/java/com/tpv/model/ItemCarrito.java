package com.tpv.model;

/**
 * Clase que representa un item en el carrito de compras
 */
public class ItemCarrito {
    private Producto producto;
    private int cantidad;
    
    public ItemCarrito(Producto producto, int cantidad) {
        this.producto = producto;
        this.cantidad = cantidad;
    }
    
    public Producto getProducto() {
        return producto;
    }
    
    public void setProducto(Producto producto) {
        this.producto = producto;
    }
    
    public int getCantidad() {
        return cantidad;
    }
    
    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }
    
    public void incrementarCantidad() {
        this.cantidad++;
    }
    
    public void decrementarCantidad() {
        if (this.cantidad > 1) {
            this.cantidad--;
        }
    }
    
    public double getTotal() {
        return producto.getPrecio() * cantidad;
    }
}
