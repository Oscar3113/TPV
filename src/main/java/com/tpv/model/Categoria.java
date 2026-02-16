package com.tpv.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Clase modelo que representa una categoría de productos
 */
public class Categoria {
    private int id;
    private String nombre;
    private String color;
    private List<Producto> productos;
    
    public Categoria() {
        this.productos = new ArrayList<>();
    }
    
    public Categoria(int id, String nombre, String color) {
        this.id = id;
        this.nombre = nombre;
        this.color = color;
        this.productos = new ArrayList<>();
    }
    
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public String getColor() {
        return color;
    }
    
    public void setColor(String color) {
        this.color = color;
    }
    
    public List<Producto> getProductos() {
        return productos;
    }
    
    public void setProductos(List<Producto> productos) {
        this.productos = productos;
    }
    
    public void agregarProducto(Producto producto) {
        this.productos.add(producto);
    }
    
    @Override
    public String toString() {
        return nombre;
    }
}
