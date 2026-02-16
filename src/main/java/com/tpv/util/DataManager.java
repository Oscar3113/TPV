package com.tpv.util;

import com.tpv.model.*;
import org.w3c.dom.*;
import javax.xml.parsers.*;
import javax.xml.transform.*;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase para gestionar el almacenamiento de datos en XML
 */
public class DataManager {
    private static final String CATEGORIAS_FILE = "categorias.xml";
    private static final String PRODUCTOS_FILE = "productos.xml";
    private static final String VENTAS_FILE = "ventas.xml";
    
    // ==================== CATEGORÍAS ====================
    
    public static void guardarCategorias(List<Categoria> categorias) {
        try {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document doc = builder.newDocument();
            
            Element root = doc.createElement("categorias");
            doc.appendChild(root);
            
            for (Categoria categoria : categorias) {
                Element catElement = doc.createElement("categoria");
                catElement.setAttribute("id", String.valueOf(categoria.getId()));
                catElement.setAttribute("nombre", categoria.getNombre());
                catElement.setAttribute("color", categoria.getColor());
                root.appendChild(catElement);
            }
            
            guardarXML(doc, CATEGORIAS_FILE);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public static List<Categoria> cargarCategorias() {
        List<Categoria> categorias = new ArrayList<>();
        try {
            File file = new File(CATEGORIAS_FILE);
            if (!file.exists()) {
                return inicializarCategoriasDefault();
            }
            
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document doc = builder.parse(file);
            
            NodeList nodeList = doc.getElementsByTagName("categoria");
            for (int i = 0; i < nodeList.getLength(); i++) {
                Element element = (Element) nodeList.item(i);
                int id = Integer.parseInt(element.getAttribute("id"));
                String nombre = element.getAttribute("nombre");
                String color = element.getAttribute("color");
                categorias.add(new Categoria(id, nombre, color));
            }
        } catch (Exception e) {
            e.printStackTrace();
            return inicializarCategoriasDefault();
        }
        return categorias;
    }
    
    private static List<Categoria> inicializarCategoriasDefault() {
        List<Categoria> categorias = new ArrayList<>();
        categorias.add(new Categoria(1, "Bebidas", "#3B82F6"));
        categorias.add(new Categoria(2, "Snacks", "#10B981"));
        categorias.add(new Categoria(3, "Comida", "#F59E0B"));
        categorias.add(new Categoria(4, "Postres", "#EF4444"));
        guardarCategorias(categorias);
        return categorias;
    }
    
    // ==================== PRODUCTOS ====================
    
    public static void guardarProductos(List<Producto> productos) {
        try {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document doc = builder.newDocument();
            
            Element root = doc.createElement("productos");
            doc.appendChild(root);
            
            for (Producto producto : productos) {
                Element prodElement = doc.createElement("producto");
                prodElement.setAttribute("id", String.valueOf(producto.getId()));
                prodElement.setAttribute("nombre", producto.getNombre());
                prodElement.setAttribute("precio", String.valueOf(producto.getPrecio()));
                prodElement.setAttribute("stock", String.valueOf(producto.getStock()));
                prodElement.setAttribute("categoria", producto.getCategoria());
                prodElement.setAttribute("icono", producto.getIcono());
                root.appendChild(prodElement);
            }
            
            guardarXML(doc, PRODUCTOS_FILE);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public static List<Producto> cargarProductos() {
        List<Producto> productos = new ArrayList<>();
        try {
            File file = new File(PRODUCTOS_FILE);
            if (!file.exists()) {
                return inicializarProductosDefault();
            }
            
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document doc = builder.parse(file);
            
            NodeList nodeList = doc.getElementsByTagName("producto");
            for (int i = 0; i < nodeList.getLength(); i++) {
                Element element = (Element) nodeList.item(i);
                int id = Integer.parseInt(element.getAttribute("id"));
                String nombre = element.getAttribute("nombre");
                double precio = Double.parseDouble(element.getAttribute("precio"));
                int stock = Integer.parseInt(element.getAttribute("stock"));
                String categoria = element.getAttribute("categoria");
                String icono = element.getAttribute("icono");
                productos.add(new Producto(id, nombre, precio, stock, categoria, icono));
            }
        } catch (Exception e) {
            e.printStackTrace();
            return inicializarProductosDefault();
        }
        return productos;
    }
    
    private static List<Producto> inicializarProductosDefault() {
        List<Producto> productos = new ArrayList<>();
        productos.add(new Producto(1, "Coca Cola", 2.50, 50, "Bebidas", "🥤"));
        productos.add(new Producto(2, "Pepsi", 2.30, 45, "Bebidas", "🥤"));
        productos.add(new Producto(3, "Fanta", 2.20, 40, "Bebidas", "🍊"));
        productos.add(new Producto(4, "Agua", 1.50, 100, "Bebidas", "💧"));
        productos.add(new Producto(5, "Patatas Fritas", 1.80, 60, "Snacks", "🍟"));
        productos.add(new Producto(6, "Doritos", 2.00, 55, "Snacks", "🌮"));
        productos.add(new Producto(7, "Chocolate", 1.50, 70, "Snacks", "🍫"));
        productos.add(new Producto(8, "Pizza", 8.50, 20, "Comida", "🍕"));
        productos.add(new Producto(9, "Hamburguesa", 6.50, 25, "Comida", "🍔"));
        productos.add(new Producto(10, "Sandwich", 4.50, 30, "Comida", "🥪"));
        productos.add(new Producto(11, "Helado", 3.50, 40, "Postres", "🍦"));
        productos.add(new Producto(12, "Tarta", 4.00, 15, "Postres", "🍰"));
        guardarProductos(productos);
        return productos;
    }
    
    // ==================== VENTAS ====================
    
    public static void guardarVentas(List<Venta> ventas) {
        try {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document doc = builder.newDocument();
            
            Element root = doc.createElement("ventas");
            doc.appendChild(root);
            
            for (Venta venta : ventas) {
                Element ventaElement = doc.createElement("venta");
                ventaElement.setAttribute("id", String.valueOf(venta.getId()));
                ventaElement.setAttribute("fecha", venta.getFechaFormateada());
                ventaElement.setAttribute("total", String.valueOf(venta.getTotal()));
                root.appendChild(ventaElement);
            }
            
            guardarXML(doc, VENTAS_FILE);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public static List<Venta> cargarVentas() {
        List<Venta> ventas = new ArrayList<>();
        try {
            File file = new File(VENTAS_FILE);
            if (!file.exists()) {
                return ventas;
            }
            
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document doc = builder.parse(file);
            
            NodeList nodeList = doc.getElementsByTagName("venta");
            for (int i = 0; i < nodeList.getLength(); i++) {
                Element element = (Element) nodeList.item(i);
                Venta venta = new Venta();
                venta.setId(Integer.parseInt(element.getAttribute("id")));
                // Aquí se cargarían los detalles completos si fuera necesario
                ventas.add(venta);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return ventas;
    }
    
    // ==================== UTILIDADES ====================
    
    private static void guardarXML(Document doc, String filename) throws TransformerException {
        TransformerFactory transformerFactory = TransformerFactory.newInstance();
        Transformer transformer = transformerFactory.newTransformer();
        transformer.setOutputProperty(OutputKeys.INDENT, "yes");
        transformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "2");
        
        DOMSource source = new DOMSource(doc);
        StreamResult result = new StreamResult(new File(filename));
        transformer.transform(source, result);
    }
}
