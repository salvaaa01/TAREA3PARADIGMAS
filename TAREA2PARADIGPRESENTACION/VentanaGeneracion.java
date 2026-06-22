package TAREA2PARADIGPRESENTACION;
package src.frontend;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import src.backend.*;

// Hereda de JFrame e implementa el contrato ObservadorRutina para escuchar al controlador
public class VentanaGeneracion extends JFrame implements ObservadorRutina {
    // Almacena la referencia del controlador para poder enviarle peticiones
    private Controlador controlador;
    // Campos de texto para que el usuario escriba los límites y parámetros
    private JTextField txtMin, txtMax, txtTipo;

    // Constructor que levanta la interfaz gráfica del formulario
    public VentanaGeneracion(Controlador controlador) {
        // Guarda el controlador proporcionado
        this.controlador = controlador;
        // Se auto-registra en la lista del controlador para recibir avisos cuando genere la rutina
        controlador.suscribir(this);

        // Configuración estética básica de la ventana (título, tamaño, posición)
        setTitle("Configurar Rutina");
        setSize(300, 200);
        setLocationRelativeTo(null);
        // Layout de formulario: 4 filas, 2 columnas para etiquetas y cuadros de texto
        setLayout(new GridLayout(4, 2));

        // Inicializa los cuadros de texto vacíos
        txtMin = new JTextField();
        txtMax = new JTextField();
        txtTipo = new JTextField();

        // Agrega textos estáticos y sus respectivos campos dinámicos a la grilla
        add(new JLabel("Intensidad Mínima:")); add(txtMin);
        add(new JLabel("Intensidad Máxima:")); add(txtMax);
        add(new JLabel("Tipo de Ejercicio:")); add(txtTipo);

        // Crea el botón que dispara la validación del formulario
        JButton btnGenerar = new JButton("Generar");
        // Asigna la tarea a ejecutar al presionar el botón
        btnGenerar.addActionListener(e -> {
            try {
                // Captura el texto mínimo y lo transforma a entero numérico
                int min = Integer.parseInt(txtMin.getText());
                // Captura el texto máximo y lo transforma a entero numérico
                int max = Integer.parseInt(txtMax.getText());
                // Captura el texto del tipo de categoría
                String tipo = txtTipo.getText();
                
                // Ejecuta la función principal del backend inyectando los datos del usuario
                controlador.generarRutina(min, max, tipo);
            // Captura si el usuario escribe "hola" en vez de un número para la intensidad
            } catch (NumberFormatException ex) {
                // Alerta al usuario visualmente de su error de tipeo sin romper el programa
                JOptionPane.showMessageDialog(this, "Las intensidades deben ser números enteros.", "Error de Formato", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        // Añade un panel vacío para empujar visualmente el botón al lado derecho (truco de Layout)
        add(new JLabel()); 
        // Pega el botón al panel inferior derecho
        add(btnGenerar);
    }

    // Sobrescribe el método del contrato: Se ejecuta automáticamente si el controlador tuvo éxito
    @Override
    public void onRutinaGenerada(List<Ejercicio> rutina) {
        // Construye la ventana final pasándole los ejercicios resultantes y el controlador
        VentanaRevision vr = new VentanaRevision(rutina, controlador);
        // Muestra la ventana con los resultados
        vr.setVisible(true);
        // Elimina de la memoria la ventana de formulario actual (ya no se necesita)
        this.dispose();
    }

    // Sobrescribe el método del contrato: Se ejecuta automáticamente si el controlador falló
    @Override
    public void onError(String mensaje) {
        // Dispara un pop-up nativo mostrando el mensaje de error construido en el backend
        JOptionPane.showMessageDialog(this, mensaje, "Aviso", JOptionPane.WARNING_MESSAGE);
    }
}