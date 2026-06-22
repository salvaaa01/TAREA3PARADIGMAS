package TAREA2PARADIGMAS.src;

import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

import TAREA2PARADIGMAS.src.backend.Controlador;
import TAREA2PARADIGMAS.src.frontend.VentanaPrincipal;

public class App {
    public static void main(String[] args) {
        Controlador controlador = new Controlador();
        
        SwingUtilities.invokeLater(() -> {
            try {
                controlador.cargarDesdeCSV("TAREA2/ejercicios.csv");
                new VentanaPrincipal(controlador).setVisible(true);
            } catch (Exception e) {
                // Si el archivo no existe o está malo, se lo mostramos al usuario en una ventana 
                JOptionPane.showMessageDialog(null, 
                    "Error al iniciar el sistema:\n" + e.getMessage(), 
                    "Error Crítico", JOptionPane.ERROR_MESSAGE);
                System.exit(1);
            }
        });
    }
}