package TAREA2PARADIGPRESENTACION;
// Paquete correspondiente a la interfaz
package src.frontend;

// Importa herramientas para el manejo de hilos en interfaces gráficas
import javax.swing.SwingUtilities;
// Importa los cuadros de diálogo para alertas
import javax.swing.JOptionPane;
// Importa el controlador desde el paquete backend
import src.backend.Controlador;

// Clase principal que inicializa todo el programa
public class App {
    // Punto de entrada estandarizado para aplicaciones Java
    public static void main(String[] args) {
        // Delega la creación visual al hilo especial de eventos de Swing (buenas prácticas)
        SwingUtilities.invokeLater(() -> {
            try {
                // Construye el objeto que administrará la lógica de negocio
                Controlador controlador = new Controlador();
                // Ordena al controlador leer y parsear la base de datos CSV en disco
                controlador.cargarEjercicios("ejercicios.csv");
                
                // Crea la primera ventana pasándole el controlador inyectado como dependencia
                VentanaPrincipal ventana = new VentanaPrincipal(controlador);
                // Hace que la ventana principal sea visible para el usuario
                ventana.setVisible(true);
            // Captura errores graves de inicio, como que el archivo CSV no exista
            } catch (Exception e) {
                // Congela el arranque y muestra una alerta visual con el motivo del fallo
                JOptionPane.showMessageDialog(null, "Error al iniciar el sistema:\n" + e.getMessage(), "Error Crítico", JOptionPane.ERROR_MESSAGE);
                // Cierra abruptamente el programa indicando código de error a la consola del SO
                System.exit(1);
            }
        });
    }
}