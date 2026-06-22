package TAREA2PARADIGPRESENTACION;
package src.frontend;

// Importa todas las herramientas visuales de Swing (botones, paneles, ventanas)
import javax.swing.*;
// Importa herramientas de disposición y layout
import java.awt.*;
import src.backend.Controlador;

// Hereda de JFrame para comportarse como una ventana de sistema operativo
public class VentanaPrincipal extends JFrame {
    
    // Constructor que recibe el cerebro del sistema
    public VentanaPrincipal(Controlador controlador) {
        // Asigna el texto a la barra de título de la ventana
        setTitle("Sistema de Generación de Rutinas");
        // Define las dimensiones iniciales (ancho x alto) de la ventana en píxeles
        setSize(400, 300);
        // Indica que al cerrar esta ventana con la 'X', se cierre todo el programa en Java
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        // Centra automáticamente la ventana en la pantalla del usuario
        setLocationRelativeTo(null);
        // Define una disposición en forma de cuadrícula de 3 filas y 1 columna
        setLayout(new GridLayout(3, 1));

        // Construye una etiqueta de texto informativo para el menú
        JLabel lblTitulo = new JLabel("Menú Principal", SwingConstants.CENTER);
        // Construye el botón que abrirá la sección de crear rutinas
        JButton btnGenerar = new JButton("Generar Rutina");
        // Construye un botón de salida
        JButton btnSalir = new JButton("Salir");

        // Acción: Qué hacer al hacer clic en Generar Rutina
        btnGenerar.addActionListener(e -> {
            // Crea la siguiente ventana de configuración pasando el controlador
            VentanaGeneracion vg = new VentanaGeneracion(controlador);
            // Muestra la nueva ventana de configuración
            vg.setVisible(true);
            // Oculta temporalmente la ventana del menú principal
            this.dispose(); 
        });

        // Acción: Qué hacer al hacer clic en Salir
        btnSalir.addActionListener(e -> System.exit(0)); // Mata el proceso de la aplicación

        // Pega el texto a la ventana
        add(lblTitulo);
        // Pega el botón generar a la ventana
        add(btnGenerar);
        // Pega el botón salir a la ventana
        add(btnSalir);
    }
}