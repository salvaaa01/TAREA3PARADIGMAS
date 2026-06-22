package BONUSTAREA3PARADIG;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Registro para almacenar el resumen de promedios de un curso.
 */
record Resumen(String codigoCurso, double promedioTareas, long conteoTareas) {}

/**
 * Registro para encapsular la lista final de resúmenes generados.
 */
record ReporteCursos(List<Resumen> resumenes) {}

/**
 * Clase encargada de procesar listas de tareas y generar reportes usando API Stream.
 * @author Agustín
 */
public class GeneradorResumen {
    
    /**
     * Procesa una lista de tareas en un solo flujo continuo.
     * @param tareas Lista de tareas a procesar
     * @return Un objeto ReporteCursos con los resúmenes calculados
     */
    public static ReporteCursos procesarTareas(List<Tarea> tareas) {
        // Se utiliza un solo flujo continuo mediante encadenamiento
        return new ReporteCursos(
            tareas.stream()
                  .collect(Collectors.groupingBy(
                      Tarea::curso,
                      Collectors.summarizingDouble(Tarea::calificacion) // Obtiene promedio y conteo a la vez
                  ))
                  .entrySet()
                  .stream()
                  .map(entry -> new Resumen(
                      entry.getKey(), 
                      entry.getValue().getAverage(), 
                      entry.getValue().getCount()
                  ))
                  .collect(Collectors.toList())
        );
    }
    
    public static void main(String[] args) {
        System.out.println("Probando el flujo único...");

        List<Tarea> misTareas = List.of(
            new Tarea("Agustín", "Paradigmas", "Resumen 1", 6.0),
            new Tarea("Salvador", "Paradigmas", "Resumen 2", 7.0),
            new Tarea("Juan", "Bases de Datos", "Proyecto Final", 5.5),
            new Tarea("Pedro", "Bases de Datos", "Diagrama", 6.5)
        );

        ReporteCursos resultado = procesarTareas(misTareas);
        System.out.println(resultado);
    }
}