package TAREA2PARADIGMAS.src.backend;

import java.io.*;
import java.util.*;
import java.util.stream.Collectors;

public class Controlador {
    private List<Ejercicio> listaEjercicios = new ArrayList<>();
    private List<ObservadorRutina> observadores = new ArrayList<>();

    // Manejo robusto de errores mediante excepciones exigido en la rúbrica
    public void cargarDesdeCSV(String ruta) throws Exception {
        listaEjercicios.clear();
        File archivo = new File(ruta);
        if (!archivo.exists()) {
            throw new FileNotFoundException("El archivo CSV no existe en la ruta indicada.");
        }

        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            int numLinea = 1;
            while ((linea = br.readLine()) != null) {
                String[] d = linea.split(",");
                if (d.length != 7) {
                    throw new IllegalArgumentException("Información incompleta o formato incorrecto en la línea " + numLinea);
                }
                listaEjercicios.add(new Ejercicio(d[0].trim(), d[1].trim(), d[2].trim(),
                    d[3].trim(), Integer.parseInt(d[4].trim()), d[5].trim(), Integer.parseInt(d[6].trim())));
                numLinea++;
            }
        } catch (NumberFormatException e) {
            throw new Exception("Error de formato numérico en el archivo CSV.");
        }
    }

    // Patrón Suscripción
    public void suscribir(ObservadorRutina obs) {
        observadores.add(obs);
    }

    // Patrón Notificación (Asincrónico)
    public void generarRutinaAsync(int c, int f, String intens, int semanaActual) {
        new Thread(() -> {
            try {
                // Simulamos un pequeño retraso para evidenciar el asincronismo
                Thread.sleep(500); 
                
                List<Ejercicio> posibles = listaEjercicios.stream()
                    .filter(e -> e.getIntensidad().equalsIgnoreCase(intens) && e.getUltimaSemanaUsado() != (semanaActual - 1))
                    .collect(Collectors.toList());

                List<Ejercicio> rutina = new ArrayList<>();
                rutina.addAll(posibles.stream().filter(e -> e.getTipo().equalsIgnoreCase("Cardiovascular")).limit(c).collect(Collectors.toList()));
                rutina.addAll(posibles.stream().filter(e -> e.getTipo().equalsIgnoreCase("Fuerza")).limit(f).collect(Collectors.toList()));

                if(rutina.isEmpty()){
                    for (ObservadorRutina obs : observadores) obs.onError("No se encontraron ejercicios disponibles con esos criterios.");
                } else {
                    for (ObservadorRutina obs : observadores) obs.onRutinaGenerada(rutina);
                }
            } catch (Exception e) {
                for (ObservadorRutina obs : observadores) obs.onError("Ocurrió un error al generar la rutina.");
            }
        }).start();
    }

    public int getTotal() { return listaEjercicios.size(); }
    public long contTipo(String t) { return listaEjercicios.stream().filter(e -> e.getTipo().equalsIgnoreCase(t)).count(); }
    public long contInt(String i) { return listaEjercicios.stream().filter(e -> e.getIntensidad().equalsIgnoreCase(i)).count(); }
}