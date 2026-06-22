package TAREA2PARADIGPRESENTACION;
package src.frontend;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import src.backend.*;

// Ventana final para mostrar uno a uno los ejercicios filtrados
public class VentanaRevision extends JFrame {
    // Almacena la sub-lista con los ejercicios que pasaron el filtro exitosamente
    private List<Ejercicio> rutina;
    // Puntero para saber en qué posición de la lista nos encontramos (inicia en 0)
    private int indiceActual = 0;
    
    // Textos interactivos de la pantalla
    private JLabel lblTituloEjercicio, lblDescripcion;
    private JButton btnSiguiente, btnTerminar;

    // Constructor que recibe la lista filtrada final
    public VentanaRevision(List<Ejercicio> rutina, Controlador controlador) {
        // Asigna la lista recibida a la variable local de la clase
        this.rutina = rutina;
        
        // Estética y configuraciones de tamaño estándar
        setTitle("Revisión de Rutina");
        setSize(400, 300);
        setLocationRelativeTo(null);
        // Layout BorderLayout reparte en Zonas: Norte, Centro, Sur
        setLayout(new BorderLayout());

        // Etiqueta grande para el nombre del ejercicio (Centro de la ventana)
        lblTituloEjercicio = new JLabel("", SwingConstants.CENTER);
        // Modifica la fuente para hacerla más grande y en negrita (Título)
        lblTituloEjercicio.setFont(new Font("Arial", Font.BOLD, 18));
        
        // Etiqueta para explicar el ejercicio
        lblDescripcion = new JLabel("", SwingConstants.CENTER);

        // Panel auxiliar para apilar título y descripción en el centro de la pantalla
        JPanel panelCentro = new JPanel(new GridLayout(2,1));
        panelCentro.add(lblTituloEjercicio);
        panelCentro.add(lblDescripcion);
        // Añade el bloque de texto al centro de la ventana general
        add(panelCentro, BorderLayout.CENTER);

        // Crea botón para pasar al siguiente elemento de la lista
        btnSiguiente = new JButton("Siguiente");
        // Crea botón para salir o terminar
        btnTerminar = new JButton("Terminar");
        // Oculta inicialmente el botón terminar hasta llegar al final de la lista
        btnTerminar.setVisible(false);

        // Panel auxiliar para alojar botones en la parte baja de la pantalla
        JPanel panelSur = new JPanel();
        panelSur.add(btnSiguiente);
        panelSur.add(btnTerminar);
        // Pega el panel de botones a la parte inferior (SUR)
        add(panelSur, BorderLayout.SOUTH);

        // Llama al método interno para cargar los datos del índice 0 (el primer ejercicio)
        actualizarVista();

        // Lógica del botón Siguiente
        btnSiguiente.addActionListener(e -> {
            // Avanza el puntero de la lista un lugar
            indiceActual++;
            // Verifica si aún quedan ejercicios por mostrar en la lista
            if (indiceActual < rutina.size()) {
                // Actualiza los textos de la ventana con la nueva posición
                actualizarVista();
            } else {
                // Si ya no quedan ejercicios, cambia a pantalla final
                lblTituloEjercicio.setText("¡Rutina Completada!");
                lblDescripcion.setText("Has finalizado los ejercicios.");
                // Desaparece el botón siguiente
                btnSiguiente.setVisible(false);
                // Aparece el botón terminar
                btnTerminar.setVisible(true);
            }
        });

        // Lógica del botón terminar (Cierra el software completo)
        btnTerminar.addActionListener(e -> System.exit(0));
    }

    // Método privado para refactorizar la actualización visual y no repetir código
    private void actualizarVista() {
        // Extrae el objeto Ejercicio que corresponde al índice actual de iteración
        Ejercicio actual = rutina.get(indiceActual);
        // Configura el título concatenando el nombre con su intensidad
        lblTituloEjercicio.setText(actual.getNombre() + " (Intensidad: " + actual.getIntensidad() + ")");
        // Configura la descripción con las instrucciones del objeto
        lblDescripcion.setText(actual.getDescripcion());
    }
}