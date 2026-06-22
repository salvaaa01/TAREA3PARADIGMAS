package TAREA2PARADIGMAS.src.frontend;

import javax.swing.*;

import TAREA2PARADIGMAS.src.backend.*;

import java.awt.*;
import java.util.List;

// Implementamos la interfaz para ser notificados
public class VentanaGeneracion extends JFrame implements ObservadorRutina {
    private Controlador controlador;
    private JButton btnGenerar;

    public VentanaGeneracion(Controlador con) {
        this.controlador = con;
        this.controlador.suscribir(this); // Nos suscribimos a los eventos del backend

        setTitle("Configurar Rutina");
        setSize(300, 250);
        setLayout(new GridLayout(5, 2, 5, 5));

        JTextField tC = new JTextField("1"), tF = new JTextField("1");
        JComboBox<String> cbI = new JComboBox<>(new String[]{"Basico", "Intermedio", "Avanzado", "Alto rendimiento"});

        add(new JLabel(" Cant. Cardio:")); add(tC);
        add(new JLabel(" Cant. Fuerza:")); add(tF);
        add(new JLabel(" Intensidad:")); add(cbI);

        btnGenerar = new JButton("Generar");
        btnGenerar.addActionListener(e -> {
            try {
                int c = Integer.parseInt(tC.getText());
                int f = Integer.parseInt(tF.getText());
                String intens = (String) cbI.getSelectedItem();
                
                btnGenerar.setEnabled(false); // Bloqueamos el botón mientras carga
                btnGenerar.setText("Procesando...");
                
                // Disparamos el mensaje al backend (Asincrónico)
                controlador.generarRutinaAsync(c, f, intens, 4);
                
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Debe ingresar números válidos.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        JButton btnVolver = new JButton("Volver");
        btnVolver.addActionListener(e -> {
            new VentanaPrincipal(controlador).setVisible(true);
            this.dispose();
        });

        add(btnVolver); add(btnGenerar);
        setLocationRelativeTo(null);
    }

    // Métodos ejecutados cuando el backend nos notifica
    @Override
    public void onRutinaGenerada(List<Ejercicio> rutinaResultante) {
        SwingUtilities.invokeLater(() -> {
            new VentanaRevision(rutinaResultante).setVisible(true);
            this.dispose();
        });
    }

    @Override
    public void onError(String mensajeError) {
        SwingUtilities.invokeLater(() -> {
            btnGenerar.setEnabled(true);
            btnGenerar.setText("Generar");
            JOptionPane.showMessageDialog(this, mensajeError, "Aviso", JOptionPane.WARNING_MESSAGE);
        });
    }
}