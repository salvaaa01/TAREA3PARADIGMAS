package TAREA2PARADIGMAS.src.backend;

import java.util.List;

public interface ObservadorRutina {
    void onRutinaGenerada(List<Ejercicio> rutinaResultante);
    void onError(String mensajeError);
}