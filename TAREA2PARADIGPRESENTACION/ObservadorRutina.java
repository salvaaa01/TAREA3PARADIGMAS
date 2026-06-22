package TAREA2PARADIGPRESENTACION;
// Define el paquete correspondiente a la lógica interna
package src.backend;

// Importa la utilidad de Listas de Java
import java.util.List;

// Interfaz que actúa como contrato para conectar el backend con el frontend sin acoplarlos
public interface ObservadorRutina {
    // Método que las ventanas deben implementar para recibir rutinas exitosas
    void onRutinaGenerada(List<Ejercicio> rutinaGenerada);
    // Método que las ventanas deben implementar para recibir notificaciones de fallos
    void onError(String mensajeError);
}