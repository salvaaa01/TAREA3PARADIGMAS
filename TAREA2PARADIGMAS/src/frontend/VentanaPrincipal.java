package TAREA2PARADIGMAS.src.frontend;

import javax.swing.*;

import TAREA2PARADIGMAS.src.backend.Controlador;

import java.awt.*;

public class VentanaPrincipal extends JFrame {
    public VentanaPrincipal(Controlador con) {
        setTitle("Panel de Carga");
        setSize(400, 450);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JTextArea stats = new JTextArea(
            "DATOS CARGADOS EXITOSAMENTE:\n\n" +
            "Total de ejercicios: " + con.getTotal() + "\n" +
            "Cardio: " + con.contTipo("Cardiovascular") + " | Fuerza: " + con.contTipo("Fuerza") + "\n\n" +
            "POR INTENSIDAD:\n" +
            "- Básico: " + con.contInt("Basico") + "\n" +
            "- Intermedio: " + con.contInt("Intermedio") + "\n" +
            "- Avanzado: " + con.contInt("Avanzado") + "\n" +
            "- Alto Rendimiento: " + con.contInt("Alto rendimiento")
        );
        stats.setEditable(false);
        stats.setMargin(new Insets(10, 10, 10, 10));
        add(new JScrollPane(stats), BorderLayout.CENTER);

        JButton btn = new JButton("Configurar Rutina >>");
        btn.addActionListener(e -> {
            new VentanaGeneracion(con).setVisible(true);
            this.dispose();
        });
        add(btn, BorderLayout.SOUTH);
        setLocationRelativeTo(null);
    }
}