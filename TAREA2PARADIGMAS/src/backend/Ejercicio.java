package TAREA2PARADIGMAS.src.backend;

public class Ejercicio {
    private String nombre, tipo, intensidad, descripcion;
    private int tiempoMinutos, ultimaSemanaUsado;

    public Ejercicio(String codigo, String nombre, String tipo, String intensidad, 
                     int tiempoMinutos, String descripcion, int ultimaSemanaUsado) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.intensidad = intensidad;
        this.tiempoMinutos = tiempoMinutos;
        this.descripcion = descripcion;
        this.ultimaSemanaUsado = ultimaSemanaUsado;
    }

    public String getNombre() { return nombre; }
    public String getTipo() { return tipo; }
    public String getIntensidad() { return intensidad; }
    public int getTiempoMinutos() { return tiempoMinutos; }
    public String getDescripcion() { return descripcion; }
    public int getUltimaSemanaUsado() { return ultimaSemanaUsado; }

    @Override
    public String toString() { return nombre + " [" + tipo + "]"; }
}