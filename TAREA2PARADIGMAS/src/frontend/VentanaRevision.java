package TAREA2PARADIGMAS.src.frontend;

import javax.swing.*;

import TAREA2PARADIGMAS.src.backend.Ejercicio;

import java.awt.*;
import java.util.List;

public class VentanaRevision extends JFrame {
    private List<Ejercicio> rutina;
    private int index = 0;
    private JLabel info = new JLabel("", SwingConstants.CENTER);
    private JTextArea desc = new JTextArea();
    private JButton btnAnt = new JButton("Anterior"), btnSig = new JButton("Siguiente");

    public VentanaRevision(List<Ejercicio> r) {
        this.rutina = r;
        setTitle("Revisión de Ejercicios");
        setSize(400, 300);
        setLayout(new BorderLayout());

        desc.setLineWrap(true); desc.setEditable(false);
        add(info, BorderLayout.NORTH);
        add(new JScrollPane(desc), BorderLayout.CENTER);

        JPanel pB = new JPanel();
        pB.add(btnAnt); pB.add(btnSig);
        add(pB, BorderLayout.SOUTH);

        btnAnt.addActionListener(e -> { index--; actualizar(); });
        btnSig.addActionListener(e -> {
            if(btnSig.getText().equals("Resumen de la rutina")) {
                int totalTiempo = rutina.stream().mapToInt(Ejercicio::getTiempoMinutos).sum();
                long cardio = rutina.stream().filter(ej -> ej.getTipo().equalsIgnoreCase("Cardiovascular")).count();
                long fuerza = rutina.stream().filter(ej -> ej.getTipo().equalsIgnoreCase("Fuerza")).count();
                
                JOptionPane.showMessageDialog(this, 
                    "RESUMEN FINAL\n--------------------\n" +
                    "Cardio: " + cardio + "\nFuerza: " + fuerza + "\n" +
                    "Tiempo Total Estimado: " + totalTiempo + " min", 
                    "Resumen de la Rutina", JOptionPane.INFORMATION_MESSAGE);
                System.exit(0);
            } else { index++; actualizar(); }
        });
        actualizar();
        setLocationRelativeTo(null);
    }

    private void actualizar() {
        Ejercicio e = rutina.get(index);
        info.setText("<html><center><br><b>" + e.getNombre() + "</b><br>Tipo: " + e.getTipo() + " | Intensidad: " + e.getIntensidad() + " | " + e.getTiempoMinutos() + " min<br></center></html>");
        desc.setText("\nInstrucciones de ejecución:\n" + e.getDescripcion());
        
        btnAnt.setEnabled(index > 0);
        btnSig.setText(index == rutina.size() - 1 ? "Resumen de la rutina" : "Siguiente");
    }
}