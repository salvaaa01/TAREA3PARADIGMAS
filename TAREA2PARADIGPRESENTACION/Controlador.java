// Ubicación del archivo en el paquete de lógica
package TAREA2PARADIGPRESENTACION;

// Importa librerías para manejo de archivos y lectura de datos
import java.io.*;
// Importa librerías de estructuras de datos estándar (List, ArrayList)
import java.util.*;
// Importa la utilidad para transformar y recolectar datos de flujos funcionales
import java.util.stream.Collectors;

// Clase principal que gestiona las operaciones y el estado de la aplicación
public class Controlador {
    // Memoria principal: Lista que almacena todos los ejercicios leídos del CSV
    private List<Ejercicio> listaEjercicios = new ArrayList<>();
    // Lista de componentes gráficos que están esperando respuestas del controlador
    private List<ObservadorRutina> observadores = new ArrayList<>();

    // Método responsable de procesar el archivo de texto y convertirlo en objetos
    public void cargarEjercicios(String ruta) throws Exception {
        // Apunta al archivo físico en el disco duro usando la ruta provista
        File archivo = new File(ruta);
        // Valida la existencia del archivo para evitar errores de lectura nula
        if (!archivo.exists()) {
            // Detiene el proceso y avisa que el archivo no fue encontrado
            throw new FileNotFoundException("El archivo CSV no existe en la ruta indicada: " + ruta);
        }

        // Abre el archivo usando un lector con buffer para optimizar memoria (se cierra solo al terminar)
        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            // Variable temporal para guardar el texto de la línea actual
            String linea;
            // Variable para rastrear la línea exacta en caso de error de formato
            int numLinea = 1;
            
            // Bucle que lee hasta llegar al final del documento (null)
            while ((linea = br.readLine()) != null) {
                // Fragmenta el texto de la línea separándolo por cada punto y coma
                String[] d = linea.split(";");
                // Verifica que existan exactamente 5 columnas de datos
                if (d.length != 5) {
                    // Detiene la carga si falta algún dato en la fila actual
                    throw new IllegalArgumentException("Información incompleta en la línea " + numLinea);
                }
                
                // Extrae y transforma la columna de intensidad de texto a número entero
                int intensidad = Integer.parseInt(d[3].trim());
                // Crea el objeto Ejercicio limpiando espacios en blanco extraños (.trim()) y lo guarda
                listaEjercicios.add(new Ejercicio(d[0].trim(), d[1].trim(), d[2].trim(), intensidad, d[4].trim()));
                // Aumenta el contador de líneas procesadas
                numLinea++;
            }
        // Captura fallos si en la columna de intensidad hay letras en vez de números
        } catch (NumberFormatException e) {
            // Empaqueta el error de conversión en un mensaje más claro
            throw new Exception("Error de formato numérico en el archivo CSV.");
        }
    }

    // Registra una ventana en la lista de escuchas del controlador
    public void suscribir(ObservadorRutina obs) {
        observadores.add(obs);
    }

    // Método central que aplica los filtros de usuario sobre la base de datos cargada
    public void generarRutina(int min, int max, String tipo) {
        try {
            // Abre un flujo funcional sobre el total de ejercicios disponibles
            List<Ejercicio> filtrados = listaEjercicios.stream()
                // Mantiene solo los que superan el piso de intensidad requerido
                .filter(e -> e.getIntensidad() >= min)
                // Mantiene solo los que no exceden el techo de intensidad requerido
                .filter(e -> e.getIntensidad() <= max)
                // Mantiene los que coinciden en categoría, ignorando si está en mayúsculas
                .filter(e -> e.getTipo().equalsIgnoreCase(tipo))
                // Convierte el resultado del flujo funcional nuevamente a una lista estándar
                .collect(Collectors.toList());

            // Si los filtros fueron tan estrictos que eliminaron todas las opciones
            if (filtrados.isEmpty()) {
                // Avisa uno por uno a todos los observadores que la búsqueda falló
                for (ObservadorRutina obs : observadores) {
                    obs.onError("No se encontraron ejercicios con esos criterios.");
                }
                // Termina el método prematuramente para no procesar listas vacías
                return;
            }
            
            // Si hubo éxito, recorre las ventanas suscritas
            for (ObservadorRutina obs : observadores) {
                // Les envía los datos finales para que puedan dibujarlos en pantalla
                obs.onRutinaGenerada(filtrados);
            }
        // Bloque de seguridad por si falla la evaluación del stream o el envío de datos
        } catch (Exception e) {
            // Notifica un error genérico del sistema a todas las vistas
            for (ObservadorRutina obs : observadores) {
                obs.onError("Ocurrió un error inesperado al generar la rutina.");
            }
        }
    }

    // Método utilitario para saber el volumen total de la base de datos
    public int getTotales() { return listaEjercicios.size(); }
    
    // Método utilitario que cuenta cuántos ejercicios existen de una categoría específica usando Streams
    public long cantTipo(String tipo) { 
        return listaEjercicios.stream().filter(e -> e.getTipo().equalsIgnoreCase(tipo)).count(); 
    }
}