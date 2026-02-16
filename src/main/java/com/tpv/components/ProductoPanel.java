package com.tpv.components;

import com.tpv.model.Producto;
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/**
 * Componente visual que representa un producto en el TPV
 */
public class ProductoPanel extends JPanel {
    private Producto producto;
    private JLabel lblIcono;
    private JLabel lblNombre;
    private JLabel lblPrecio;
    private JLabel lblStock;
    private boolean hover = false;
    private Runnable onDelete;
    
    public ProductoPanel(Producto producto) {
        this.producto = producto;
        initComponents();
        setupListeners();
    }
    
    public void setOnDelete(Runnable onDelete) {
        this.onDelete = onDelete;
    }
    
    private void initComponents() {
        setLayout(new BorderLayout(5, 5));
        setPreferredSize(new Dimension(145, 170));
        setMinimumSize(new Dimension(145, 170));
        setMaximumSize(new Dimension(145, 170));
        setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(229, 231, 235), 2, true),
            BorderFactory.createEmptyBorder(8, 8, 8, 8)
        ));
        setBackground(Color.WHITE);
        setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        // Panel central con icono y nombre
        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        centerPanel.setOpaque(false);
        
        // Icono - Mostrar inicial del producto
        String inicial = producto.getNombre().length() > 0 ? 
            String.valueOf(producto.getNombre().charAt(0)).toUpperCase() : "P";
        String iconoHtml = String.format(
            "<html><div style='text-align:center;font-size:48px;font-weight:bold;line-height:60px;color:#2563eb;'>%s</div></html>", 
            inicial
        );
        lblIcono = new JLabel(iconoHtml);
        lblIcono.setHorizontalAlignment(SwingConstants.CENTER);
        lblIcono.setAlignmentX(Component.CENTER_ALIGNMENT);
        lblIcono.setPreferredSize(new Dimension(120, 65));
        centerPanel.add(lblIcono);
        
        centerPanel.add(Box.createVerticalStrut(5));
        
        // Nombre
        String nombreHtml = String.format(
            "<html><div style='text-align:center;'>%s</div></html>", 
            producto.getNombre()
        );
        lblNombre = new JLabel(nombreHtml);
        lblNombre.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lblNombre.setAlignmentX(Component.CENTER_ALIGNMENT);
        lblNombre.setHorizontalAlignment(SwingConstants.CENTER);
        centerPanel.add(lblNombre);
        
        add(centerPanel, BorderLayout.CENTER);
        
        // Panel inferior con precio y stock
        JPanel bottomPanel = new JPanel(new GridLayout(2, 1, 0, 2));
        bottomPanel.setOpaque(false);
        
        // Precio
        lblPrecio = new JLabel(String.format("%.2f €", producto.getPrecio()));
        lblPrecio.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblPrecio.setForeground(new Color(16, 185, 129));
        lblPrecio.setHorizontalAlignment(SwingConstants.CENTER);
        bottomPanel.add(lblPrecio);
        
        // Stock
        lblStock = new JLabel("Stock: " + producto.getStock());
        lblStock.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        lblStock.setForeground(new Color(107, 114, 128));
        lblStock.setHorizontalAlignment(SwingConstants.CENTER);
        bottomPanel.add(lblStock);
        
        add(bottomPanel, BorderLayout.SOUTH);
    }
    
    private void setupListeners() {
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                hover = true;
                setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(37, 99, 235), 2, true),
                    BorderFactory.createEmptyBorder(8, 8, 8, 8)
                ));
                setBackground(new Color(239, 246, 255));
            }
            
            @Override
            public void mouseExited(MouseEvent e) {
                hover = false;
                setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(229, 231, 235), 2, true),
                    BorderFactory.createEmptyBorder(8, 8, 8, 8)
                ));
                setBackground(Color.WHITE);
            }
            
            @Override
            public void mousePressed(MouseEvent e) {
                if (e.isPopupTrigger() || SwingUtilities.isRightMouseButton(e)) {
                    mostrarMenuContextual(e);
                }
            }
            
            @Override
            public void mouseReleased(MouseEvent e) {
                if (e.isPopupTrigger() || SwingUtilities.isRightMouseButton(e)) {
                    mostrarMenuContextual(e);
                }
            }
        });
    }
    
    private void mostrarMenuContextual(MouseEvent e) {
        JPopupMenu menu = new JPopupMenu();
        
        JMenuItem itemEliminar = new JMenuItem("Eliminar producto");
        itemEliminar.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        itemEliminar.addActionListener(ev -> {
            int respuesta = JOptionPane.showConfirmDialog(
                this,
                "¿Estás seguro de eliminar el producto: " + producto.getNombre() + "?",
                "Confirmar eliminación",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
            );
            
            if (respuesta == JOptionPane.YES_OPTION && onDelete != null) {
                onDelete.run();
            }
        });
        
        menu.add(itemEliminar);
        menu.show(this, e.getX(), e.getY());
    }
    
    public Producto getProducto() {
        return producto;
    }
    
    public void actualizarStock(int nuevoStock) {
        producto.setStock(nuevoStock);
        lblStock.setText("Stock: " + nuevoStock);
    }
}
