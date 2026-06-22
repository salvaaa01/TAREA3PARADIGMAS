package BONUSTAREA3PARADIG;
public record Tarea(String autor, String curso, String contenido, double calificacion) {

    public Tarea recorregir(double nuevaCalificacion){
        return new Tarea(autor,curso, contenido, nuevaCalificacion);
    }

    public Tarea actualizarContenido(String nuevoContenido){
        return new Tarea(autor,curso, nuevoContenido,calificacion);
    }

    public String toString(){
        return "Tarea - autor: " + autor + " - curso: " + curso + " - contenido: " + contenido + " - calificacion: " + calificacion;
    }

}
