package com.tpv;

import com.formdev.flatlaf.FlatLightLaf;
import com.tpv.ui.TPVPanel;
import javax.swing.*;

/**
 * Clase principal que inicia el TPV Profesional
 */
public class Main {
    
    public static void main(String[] args) {
        // Configurar Look and Feel moderno
        try {
            FlatLightLaf.setup();
            // Configurar propiedades del Look and Feel
            UIManager.put("Button.arc", 10);
            UIManager.put("Component.arc", 10);
            UIManager.put("ProgressBar.arc", 10);
            UIManager.put("TextComponent.arc", 10);
        } catch (Exception e) {
            System.err.println("No se pudo cargar FlatLaf. Usando Look and Feel por defecto.");
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
        
        // Iniciar aplicación en el Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            TPVPanel frame = new TPVPanel();
            frame.setVisible(true);
        });
    }
}
