package com.tpv.ui;

import com.formdev.flatlaf.FlatLightLaf;
import com.tpv.components.ProductoPanel;
import com.tpv.model.*;
import com.tpv.util.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;
import java.awt.event.*;
import java.io.File;
import java.text.DecimalFormat;
import java.util.*;
import java.util.List;

/**
 * Panel principal del TPV con interfaz mejorada
 */
public class TPVPanel extends JFrame {
    // Datos
    private List<Categoria> categorias;
    private List<Producto> productos;
    private List<ItemCarrito> carrito;
    private List<Venta> ventas;
    private String categoriaSeleccionada = null;
    
    // Componentes UI
    private JPanel panelProductos;
    private JPanel panelCategorias;
    private JTextField txtBuscar;
    private JTable tablaCarrito;
    private DefaultTableModel modeloTabla;
    private JLabel lblSubtotal;
    private JLabel lblIVA;
    private JLabel lblTotal;
    private JLabel lblNumItems;
    
    // Formato de números
    private DecimalFormat df = new DecimalFormat("#,##0.00");
    
    public TPVPanel() {
        cargarDatos();
        initComponents();
        setLocationRelativeTo(null);
    }
    
    private void cargarDatos() {
        categorias = DataManager.cargarCategorias();
        productos = DataManager.cargarProductos();
        ventas = DataManager.cargarVentas();
        carrito = new ArrayList<>();
    }
    
    private void initComponents() {
        setTitle("TPV Profesional - Sistema de Punto de Venta");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(1200, 700));
        
        // Panel principal con BorderLayout
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(243, 244, 246));
        
        // ===== HEADER =====
        mainPanel.add(crearHeader(), BorderLayout.NORTH);
        
        // ===== CONTENIDO CENTRAL =====
        JPanel centerPanel = new JPanel(new BorderLayout(15, 15));
        centerPanel.setBackground(new Color(243, 244, 246));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        
        // Panel izquierdo (productos)
        JPanel leftPanel = crearPanelProductos();
        centerPanel.add(leftPanel, BorderLayout.CENTER);
        
        // Panel derecho (carrito)
        JPanel rightPanel = crearPanelCarrito();
        rightPanel.setPreferredSize(new Dimension(380, 0));
        centerPanel.add(rightPanel, BorderLayout.EAST);
        
        mainPanel.add(centerPanel, BorderLayout.CENTER);
        
        setContentPane(mainPanel);
        pack();
    }
    
    private JPanel crearHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(37, 99, 235));
        header.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        
        // Título
        JLabel lblTitulo = new JLabel("TPV PROFESIONAL");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 24));
        lblTitulo.setForeground(Color.WHITE);
        header.add(lblTitulo, BorderLayout.WEST);
        
        // Panel de botones
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        panelBotones.setOpaque(false);
        
        JButton btnHistorial = crearBotonHeader("Historial", e -> mostrarHistorial());
        JButton btnNuevoProducto = crearBotonHeader("Nuevo Producto", e -> mostrarDialogoProducto());
        JButton btnCategorias = crearBotonHeader("Categorías", e -> mostrarDialogoCategorias());
        
        panelBotones.add(btnHistorial);
        panelBotones.add(btnNuevoProducto);
        panelBotones.add(btnCategorias);
        
        header.add(panelBotones, BorderLayout.EAST);
        
        return header;
    }
    
    private JButton crearBotonHeader(String texto, ActionListener listener) {
        JButton btn = new JButton(texto);
        btn.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        btn.setForeground(Color.WHITE);
        btn.setBackground(new Color(37, 99, 235));
        btn.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.WHITE, 2, true),
            BorderFactory.createEmptyBorder(8, 15, 8, 15)
        ));
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.addActionListener(listener);
        
        btn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                btn.setBackground(new Color(30, 64, 175));
            }
            
            @Override
            public void mouseExited(MouseEvent e) {
                btn.setBackground(new Color(37, 99, 235));
            }
        });
        
        return btn;
    }
    
    private JPanel crearPanelProductos() {
        JPanel panel = new JPanel(new BorderLayout(0, 12));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(229, 231, 235), 1, true),
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));
        
        // Header del panel
        JLabel lblTitulo = new JLabel("Productos");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        panel.add(lblTitulo, BorderLayout.NORTH);
        
        // Panel central con categorías, búsqueda y productos
        JPanel centerPanel = new JPanel(new BorderLayout(0, 12));
        centerPanel.setBackground(Color.WHITE);
        
        // Buscador
        JPanel searchPanel = new JPanel(new BorderLayout());
        searchPanel.setBackground(Color.WHITE);
        
        txtBuscar = new JTextField();
        txtBuscar.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtBuscar.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(229, 231, 235), 2, true),
            BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
        txtBuscar.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                filtrarProductos();
            }
        });
        
        JLabel lblLupa = new JLabel("Buscar");
        lblLupa.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblLupa.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 10));
        
        searchPanel.add(txtBuscar, BorderLayout.CENTER);
        searchPanel.add(lblLupa, BorderLayout.EAST);
        
        centerPanel.add(searchPanel, BorderLayout.NORTH);
        
        // Panel de categorías
        panelCategorias = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
        panelCategorias.setBackground(Color.WHITE);
        cargarCategorias();
        centerPanel.add(panelCategorias, BorderLayout.CENTER);
        
        // Panel de productos con scroll
        panelProductos = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 12));
        panelProductos.setBackground(Color.WHITE);
        
        JScrollPane scrollProductos = new JScrollPane(panelProductos);
        scrollProductos.setBorder(null);
        scrollProductos.getVerticalScrollBar().setUnitIncrement(16);
        
        JPanel productosContainer = new JPanel(new BorderLayout());
        productosContainer.setBackground(Color.WHITE);
        productosContainer.add(scrollProductos, BorderLayout.CENTER);
        productosContainer.setPreferredSize(new Dimension(0, 450));
        
        centerPanel.add(productosContainer, BorderLayout.SOUTH);
        
        panel.add(centerPanel, BorderLayout.CENTER);
        
        cargarProductos();
        
        return panel;
    }
    
    private void cargarCategorias() {
        panelCategorias.removeAll();
        
        // Botón "Todos"
        JButton btnTodos = crearBotonCategoria("Todos", null);
        panelCategorias.add(btnTodos);
        
        // Botones de categorías
        for (Categoria cat : categorias) {
            JButton btnCat = crearBotonCategoria(cat.getNombre(), cat.getNombre());
            panelCategorias.add(btnCat);
        }
        
        panelCategorias.revalidate();
        panelCategorias.repaint();
    }
    
    private JButton crearBotonCategoria(String texto, String categoria) {
        JButton btn = new JButton(texto);
        btn.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(229, 231, 235), 2, true),
            BorderFactory.createEmptyBorder(8, 15, 8, 15)
        ));
        
        boolean esSeleccionado = (categoria == null && categoriaSeleccionada == null) ||
                                (categoria != null && categoria.equals(categoriaSeleccionada));
        
        if (esSeleccionado) {
            btn.setBackground(new Color(37, 99, 235));
            btn.setForeground(Color.WHITE);
        } else {
            btn.setBackground(Color.WHITE);
            btn.setForeground(Color.BLACK);
        }
        
        btn.addActionListener(e -> {
            categoriaSeleccionada = categoria;
            cargarCategorias();
            filtrarProductos();
        });
        
        if (!esSeleccionado) {
            btn.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent e) {
                    btn.setBackground(new Color(239, 246, 255));
                    btn.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(new Color(37, 99, 235), 2, true),
                        BorderFactory.createEmptyBorder(8, 15, 8, 15)
                    ));
                }
                
                @Override
                public void mouseExited(MouseEvent e) {
                    btn.setBackground(Color.WHITE);
                    btn.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(new Color(229, 231, 235), 2, true),
                        BorderFactory.createEmptyBorder(8, 15, 8, 15)
                    ));
                }
            });
        }
        
        return btn;
    }
    
    private void cargarProductos() {
        panelProductos.removeAll();
        
        List<Producto> productosFiltrados = filtrarProductosLista();
        
        for (Producto prod : productosFiltrados) {
            ProductoPanel panelProd = new ProductoPanel(prod);
            
            // Click izquierdo: Agregar al carrito
            panelProd.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    if (SwingUtilities.isLeftMouseButton(e)) {
                        agregarAlCarrito(prod);
                    }
                }
            });
            
            // Configurar acción de eliminar
            panelProd.setOnDelete(() -> {
                eliminarProducto(prod);
            });
            
            panelProductos.add(panelProd);
        }
        
        panelProductos.revalidate();
        panelProductos.repaint();
    }
    
    private List<Producto> filtrarProductosLista() {
        String busqueda = txtBuscar.getText().toLowerCase();
        List<Producto> filtrados = new ArrayList<>();
        
        for (Producto prod : productos) {
            boolean coincideCategoria = (categoriaSeleccionada == null || 
                                        prod.getCategoria().equals(categoriaSeleccionada));
            boolean coincideBusqueda = (busqueda.isEmpty() || 
                                       prod.getNombre().toLowerCase().contains(busqueda));
            
            if (coincideCategoria && coincideBusqueda) {
                filtrados.add(prod);
            }
        }
        
        return filtrados;
    }
    
    private void filtrarProductos() {
        cargarProductos();
    }
    
    private JPanel crearPanelCarrito() {
        JPanel panel = new JPanel(new BorderLayout(0, 12));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(229, 231, 235), 1, true),
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));
        
        // Header
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(Color.WHITE);
        
        JLabel lblTitulo = new JLabel("Carrito");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        headerPanel.add(lblTitulo, BorderLayout.WEST);
        
        lblNumItems = new JLabel("0 items");
        lblNumItems.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblNumItems.setForeground(Color.WHITE);
        lblNumItems.setBackground(new Color(16, 185, 129));
        lblNumItems.setOpaque(true);
        lblNumItems.setBorder(BorderFactory.createEmptyBorder(4, 10, 4, 10));
        headerPanel.add(lblNumItems, BorderLayout.EAST);
        
        panel.add(headerPanel, BorderLayout.NORTH);
        
        // Tabla de items
        String[] columnas = {"Cant.", "Producto", "Precio", "Total"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        tablaCarrito = new JTable(modeloTabla);
        tablaCarrito.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        tablaCarrito.setRowHeight(35);
        tablaCarrito.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        tablaCarrito.getTableHeader().setBackground(new Color(37, 99, 235));
        tablaCarrito.getTableHeader().setForeground(Color.WHITE);
        
        tablaCarrito.getColumnModel().getColumn(0).setPreferredWidth(50);
        tablaCarrito.getColumnModel().getColumn(1).setPreferredWidth(120);
        tablaCarrito.getColumnModel().getColumn(2).setPreferredWidth(70);
        tablaCarrito.getColumnModel().getColumn(3).setPreferredWidth(70);
        
        JScrollPane scrollTabla = new JScrollPane(tablaCarrito);
        scrollTabla.setPreferredSize(new Dimension(0, 300));
        panel.add(scrollTabla, BorderLayout.CENTER);
        
        // Panel de totales y botones
        JPanel bottomPanel = new JPanel(new BorderLayout(0, 10));
        bottomPanel.setBackground(Color.WHITE);
        
        // Totales
        JPanel panelTotales = new JPanel(new GridLayout(3, 2, 5, 8));
        panelTotales.setBackground(Color.WHITE);
        panelTotales.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(2, 0, 0, 0, new Color(229, 231, 235)),
            BorderFactory.createEmptyBorder(12, 0, 12, 0)
        ));
        
        panelTotales.add(crearLabelTotales("Subtotal:"));
        lblSubtotal = crearLabelValor("0.00 €");
        panelTotales.add(lblSubtotal);
        
        panelTotales.add(crearLabelTotales("IVA (21%):"));
        lblIVA = crearLabelValor("0.00 €");
        panelTotales.add(lblIVA);
        
        JLabel lblTotalTexto = new JLabel("TOTAL:");
        lblTotalTexto.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblTotalTexto.setForeground(new Color(37, 99, 235));
        panelTotales.add(lblTotalTexto);
        
        lblTotal = new JLabel("0.00 €");
        lblTotal.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblTotal.setForeground(new Color(37, 99, 235));
        lblTotal.setHorizontalAlignment(SwingConstants.RIGHT);
        panelTotales.add(lblTotal);
        
        bottomPanel.add(panelTotales, BorderLayout.NORTH);
        
        // Botones
        JPanel panelBotones = new JPanel(new GridLayout(1, 2, 10, 0));
        panelBotones.setBackground(Color.WHITE);
        
        JButton btnLimpiar = new JButton("Limpiar");
        btnLimpiar.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnLimpiar.setBackground(new Color(239, 68, 68));
        btnLimpiar.setForeground(Color.WHITE);
        btnLimpiar.setBorder(BorderFactory.createEmptyBorder(12, 0, 12, 0));
        btnLimpiar.setFocusPainted(false);
        btnLimpiar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnLimpiar.addActionListener(e -> limpiarCarrito());
        
        JButton btnCobrar = new JButton("Cobrar");
        btnCobrar.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnCobrar.setBackground(new Color(16, 185, 129));
        btnCobrar.setForeground(Color.WHITE);
        btnCobrar.setBorder(BorderFactory.createEmptyBorder(12, 0, 12, 0));
        btnCobrar.setFocusPainted(false);
        btnCobrar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnCobrar.addActionListener(e -> realizarVenta());
        
        panelBotones.add(btnLimpiar);
        panelBotones.add(btnCobrar);
        
        bottomPanel.add(panelBotones, BorderLayout.SOUTH);
        
        panel.add(bottomPanel, BorderLayout.SOUTH);
        
        return panel;
    }
    
    private JLabel crearLabelTotales(String texto) {
        JLabel lbl = new JLabel(texto);
        lbl.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        return lbl;
    }
    
    private JLabel crearLabelValor(String texto) {
        JLabel lbl = new JLabel(texto);
        lbl.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lbl.setHorizontalAlignment(SwingConstants.RIGHT);
        return lbl;
    }
    
    private void agregarAlCarrito(Producto producto) {
        if (producto.getStock() <= 0) {
            JOptionPane.showMessageDialog(this, 
                "Producto sin stock disponible", 
                "Stock Insuficiente", 
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        ItemCarrito itemExistente = null;
        for (ItemCarrito item : carrito) {
            if (item.getProducto().getId() == producto.getId()) {
                itemExistente = item;
                break;
            }
        }
        
        if (itemExistente != null) {
            if (itemExistente.getCantidad() < producto.getStock()) {
                itemExistente.incrementarCantidad();
            } else {
                JOptionPane.showMessageDialog(this, 
                    "Stock insuficiente", 
                    "Stock Insuficiente", 
                    JOptionPane.WARNING_MESSAGE);
                return;
            }
        } else {
            carrito.add(new ItemCarrito(producto, 1));
        }
        
        actualizarCarrito();
        mostrarNotificacion(producto.getNombre() + " agregado al carrito");
    }
    
    private void actualizarCarrito() {
        modeloTabla.setRowCount(0);
        
        for (ItemCarrito item : carrito) {
            Object[] fila = {
                item.getCantidad(),
                item.getProducto().getNombre(),
                df.format(item.getProducto().getPrecio()) + " €",
                df.format(item.getTotal()) + " €"
            };
            modeloTabla.addRow(fila);
        }
        
        double subtotal = carrito.stream()
            .mapToDouble(ItemCarrito::getTotal)
            .sum();
        double iva = subtotal * 0.21;
        double total = subtotal + iva;
        
        lblSubtotal.setText(df.format(subtotal) + " €");
        lblIVA.setText(df.format(iva) + " €");
        lblTotal.setText(df.format(total) + " €");
        
        int totalItems = carrito.stream()
            .mapToInt(ItemCarrito::getCantidad)
            .sum();
        lblNumItems.setText(totalItems + " items");
    }
    
    private void limpiarCarrito() {
        if (carrito.isEmpty()) {
            return;
        }
        
        int respuesta = JOptionPane.showConfirmDialog(this, 
            "¿Estás seguro de que quieres limpiar el carrito?", 
            "Confirmar", 
            JOptionPane.YES_NO_OPTION);
        
        if (respuesta == JOptionPane.YES_OPTION) {
            carrito.clear();
            actualizarCarrito();
            mostrarNotificacion("Carrito limpiado");
        }
    }
    
    private void realizarVenta() {
        if (carrito.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "El carrito está vacío", 
                "Carrito Vacío", 
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        int idVenta = (int) System.currentTimeMillis();
        Venta venta = new Venta(idVenta, new ArrayList<>(carrito));
        
        for (ItemCarrito item : carrito) {
            Producto prod = item.getProducto();
            prod.setStock(prod.getStock() - item.getCantidad());
        }
        
        ventas.add(venta);
        DataManager.guardarVentas(ventas);
        DataManager.guardarProductos(productos);
        
        String rutaPDF = "Factura_" + idVenta + ".pdf";
        PDFGenerator.generarFactura(venta, rutaPDF);
        
        carrito.clear();
        actualizarCarrito();
        cargarProductos();
        
        JOptionPane.showMessageDialog(this, 
            "Venta completada exitosamente\nFactura generada: " + rutaPDF, 
            "Venta Exitosa", 
            JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void mostrarDialogoProducto() {
        JDialog dialog = new JDialog(this, "Nuevo Producto", true);
        dialog.setLayout(new BorderLayout(15, 15));
        dialog.setSize(400, 450);
        dialog.setLocationRelativeTo(this);
        
        JPanel formPanel = new JPanel(new GridLayout(5, 2, 10, 15));
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        formPanel.add(new JLabel("Nombre:"));
        JTextField txtNombre = new JTextField();
        formPanel.add(txtNombre);
        
        formPanel.add(new JLabel("Precio (€):"));
        JTextField txtPrecio = new JTextField();
        formPanel.add(txtPrecio);
        
        formPanel.add(new JLabel("Categoría:"));
        JComboBox<String> cmbCategoria = new JComboBox<>();
        for (Categoria cat : categorias) {
            cmbCategoria.addItem(cat.getNombre());
        }
        formPanel.add(cmbCategoria);
        
        formPanel.add(new JLabel("Stock:"));
        JTextField txtStock = new JTextField("100");
        formPanel.add(txtStock);
        
        formPanel.add(new JLabel("")); // Espacio vacío
        formPanel.add(new JLabel("")); // Espacio vacío
        
        dialog.add(formPanel, BorderLayout.CENTER);
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnGuardar = new JButton("Guardar");
        btnGuardar.addActionListener(e -> {
            try {
                int id = productos.stream()
                    .mapToInt(Producto::getId)
                    .max()
                    .orElse(0) + 1;
                
                // Usar la inicial del nombre como icono
                String nombre = txtNombre.getText();
                String icono = nombre.length() > 0 ? String.valueOf(nombre.charAt(0)).toUpperCase() : "P";
                
                Producto nuevo = new Producto(
                    id,
                    nombre,
                    Double.parseDouble(txtPrecio.getText()),
                    Integer.parseInt(txtStock.getText()),
                    cmbCategoria.getSelectedItem().toString(),
                    icono
                );
                
                productos.add(nuevo);
                DataManager.guardarProductos(productos);
                cargarProductos();
                dialog.dispose();
                mostrarNotificacion("Producto agregado exitosamente");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(dialog, "Error al guardar el producto", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        buttonPanel.add(btnGuardar);
        dialog.add(buttonPanel, BorderLayout.SOUTH);
        
        dialog.setVisible(true);
    }
    
    private void eliminarProducto(Producto producto) {
        productos.remove(producto);
        DataManager.guardarProductos(productos);
        cargarProductos();
        mostrarNotificacion("Producto eliminado: " + producto.getNombre());
    }
    
    private void mostrarDialogoCategorias() {
        JDialog dialog = new JDialog(this, "Gestión de Categorías", true);
        dialog.setLayout(new BorderLayout(10, 10));
        dialog.setSize(500, 450);
        dialog.setLocationRelativeTo(this);
        
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JPanel formPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        formPanel.add(new JLabel("Nombre:"));
        JTextField txtNombre = new JTextField(20);
        formPanel.add(txtNombre);
        
        JButton btnAgregar = new JButton("Agregar Categoría");
        btnAgregar.setBackground(new Color(16, 185, 129));
        btnAgregar.setForeground(Color.WHITE);
        btnAgregar.setFocusPainted(false);
        btnAgregar.addActionListener(e -> {
            if (!txtNombre.getText().isEmpty()) {
                int id = categorias.stream()
                    .mapToInt(Categoria::getId)
                    .max()
                    .orElse(0) + 1;
                
                Categoria nueva = new Categoria(id, txtNombre.getText(), "#3B82F6");
                categorias.add(nueva);
                DataManager.guardarCategorias(categorias);
                cargarCategorias();
                txtNombre.setText("");
                mostrarNotificacion("Categoría agregada");
                dialog.dispose();
                mostrarDialogoCategorias(); // Reabrir con la lista actualizada
            }
        });
        formPanel.add(btnAgregar);
        
        panel.add(formPanel, BorderLayout.NORTH);
        
        // Lista de categorías con botones de eliminar
        JPanel listPanel = new JPanel();
        listPanel.setLayout(new BoxLayout(listPanel, BoxLayout.Y_AXIS));
        
        for (Categoria cat : categorias) {
            JPanel itemPanel = new JPanel(new BorderLayout(10, 10));
            itemPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(229, 231, 235), 1),
                BorderFactory.createEmptyBorder(10, 15, 10, 15)
            ));
            itemPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));
            itemPanel.setBackground(Color.WHITE);
            
            JLabel lblNombre = new JLabel(cat.getNombre());
            lblNombre.setFont(new Font("Segoe UI", Font.BOLD, 14));
            itemPanel.add(lblNombre, BorderLayout.CENTER);
            
            JButton btnEliminar = new JButton("Eliminar");
            btnEliminar.setBackground(new Color(239, 68, 68));
            btnEliminar.setForeground(Color.WHITE);
            btnEliminar.setFocusPainted(false);
            btnEliminar.setCursor(new Cursor(Cursor.HAND_CURSOR));
            btnEliminar.addActionListener(e -> {
                // Contar productos en esta categoría
                long productosEnCategoria = productos.stream()
                    .filter(p -> p.getCategoria().equals(cat.getNombre()))
                    .count();
                
                String mensaje = "¿Estás seguro de eliminar la categoría '" + cat.getNombre() + "'?";
                if (productosEnCategoria > 0) {
                    mensaje += "\n¡ATENCIÓN! Se eliminarán también " + productosEnCategoria + 
                              " producto(s) de esta categoría.";
                }
                
                int respuesta = JOptionPane.showConfirmDialog(
                    dialog,
                    mensaje,
                    "Confirmar eliminación",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE
                );
                
                if (respuesta == JOptionPane.YES_OPTION) {
                    // Eliminar todos los productos de esta categoría
                    productos.removeIf(p -> p.getCategoria().equals(cat.getNombre()));
                    
                    // Eliminar la categoría
                    categorias.remove(cat);
                    
                    // Guardar cambios
                    DataManager.guardarProductos(productos);
                    DataManager.guardarCategorias(categorias);
                    
                    // Actualizar interfaz
                    cargarCategorias();
                    cargarProductos();
                    
                    String notif = "Categoría eliminada: " + cat.getNombre();
                    if (productosEnCategoria > 0) {
                        notif += " (" + productosEnCategoria + " productos eliminados)";
                    }
                    mostrarNotificacion(notif);
                    
                    dialog.dispose();
                    mostrarDialogoCategorias(); // Reabrir con la lista actualizada
                }
            });
            itemPanel.add(btnEliminar, BorderLayout.EAST);
            
            listPanel.add(itemPanel);
            listPanel.add(Box.createVerticalStrut(5));
        }
        
        JScrollPane scrollPane = new JScrollPane(listPanel);
        scrollPane.setBorder(null);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        dialog.add(panel);
        dialog.setVisible(true);
    }
    
    private void mostrarHistorial() {
        JDialog dialog = new JDialog(this, "Historial de Ventas", true);
        dialog.setSize(700, 450);
        dialog.setLocationRelativeTo(this);
        
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Título
        JLabel lblTitulo = new JLabel("Historial de Ventas");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        panel.add(lblTitulo, BorderLayout.NORTH);
        
        // Tabla con botón de descarga
        String[] columnas = {"ID", "Fecha", "Total", "Acción"};
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 3; // Solo la columna de acción es editable (botón)
            }
        };
        
        for (Venta venta : ventas) {
            modelo.addRow(new Object[]{
                venta.getId(),
                venta.getFechaFormateada(),
                df.format(venta.getTotal()) + " €",
                "Descargar"
            });
        }
        
        JTable tabla = new JTable(modelo);
        tabla.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tabla.setRowHeight(40);
        tabla.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        tabla.getTableHeader().setBackground(new Color(37, 99, 235));
        tabla.getTableHeader().setForeground(Color.WHITE);
        
        // Configurar ancho de columnas
        tabla.getColumnModel().getColumn(0).setPreferredWidth(120);
        tabla.getColumnModel().getColumn(1).setPreferredWidth(150);
        tabla.getColumnModel().getColumn(2).setPreferredWidth(100);
        tabla.getColumnModel().getColumn(3).setPreferredWidth(120);
        
        // Renderizador personalizado para la columna de botón
        tabla.getColumnModel().getColumn(3).setCellRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {
                JButton btnDescargar = new JButton("Descargar PDF");
                btnDescargar.setBackground(new Color(37, 99, 235));
                btnDescargar.setForeground(Color.WHITE);
                btnDescargar.setFocusPainted(false);
                btnDescargar.setCursor(new Cursor(Cursor.HAND_CURSOR));
                btnDescargar.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
                return btnDescargar;
            }
        });
        
        // Agregar listener para clicks en la tabla
        tabla.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int column = tabla.getColumnModel().getColumnIndexAtX(e.getX());
                int row = e.getY() / tabla.getRowHeight();
                
                if (row < tabla.getRowCount() && row >= 0 && column == 3) {
                    // Click en el botón de descargar
                    int idVenta = (int) tabla.getValueAt(row, 0);
                    Venta ventaSeleccionada = null;
                    
                    for (Venta v : ventas) {
                        if (v.getId() == idVenta) {
                            ventaSeleccionada = v;
                            break;
                        }
                    }
                    
                    if (ventaSeleccionada != null) {
                        descargarFactura(ventaSeleccionada);
                    }
                }
            }
        });
        
        JScrollPane scrollPane = new JScrollPane(tabla);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        // Panel inferior con botón de cerrar
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnCerrar = new JButton("Cerrar");
        btnCerrar.setBackground(new Color(107, 114, 128));
        btnCerrar.setForeground(Color.WHITE);
        btnCerrar.setFocusPainted(false);
        btnCerrar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnCerrar.addActionListener(e -> dialog.dispose());
        bottomPanel.add(btnCerrar);
        panel.add(bottomPanel, BorderLayout.SOUTH);
        
        dialog.add(panel);
        dialog.setVisible(true);
    }
    
    private void descargarFactura(Venta venta) {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Guardar Factura");
        fileChooser.setSelectedFile(new File("Factura_" + venta.getId() + ".pdf"));
        
        int userSelection = fileChooser.showSaveDialog(this);
        
        if (userSelection == JFileChooser.APPROVE_OPTION) {
            File fileToSave = fileChooser.getSelectedFile();
            String rutaPDF = fileToSave.getAbsolutePath();
            
            // Asegurar que el archivo tenga extensión .pdf
            if (!rutaPDF.toLowerCase().endsWith(".pdf")) {
                rutaPDF += ".pdf";
            }
            
            PDFGenerator.generarFactura(venta, rutaPDF);
            
            JOptionPane.showMessageDialog(this,
                "Factura descargada exitosamente en:\n" + rutaPDF,
                "Descarga Exitosa",
                JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    private void mostrarNotificacion(String mensaje) {
        JOptionPane optionPane = new JOptionPane(mensaje, JOptionPane.INFORMATION_MESSAGE);
        JDialog dialog = optionPane.createDialog("Notificación");
        
        javax.swing.Timer timer = new javax.swing.Timer(2000, e -> dialog.dispose());
        timer.setRepeats(false);
        timer.start();
        
        dialog.setVisible(true);
    }
}
