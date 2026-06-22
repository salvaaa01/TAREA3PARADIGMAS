package TAREA2PARADIGPRESENTACION;

// Define la clase Ejercicio que representa la estructura de un objeto de datos
public class Ejercicio {
    // Atributo privado para proteger el código identificador del ejercicio
    private String codigo;
    // Atributo privado para almacenar el nombre del ejercicio
    private String nombre;
    // Atributo privado para clasificar la categoría (Cardio, Fuerza, etc.)
    private String tipo;
    // Atributo privado para medir la dificultad en formato numérico
    private int intensidad;
    // Atributo privado para guardar la descripción de la actividad
    private String descripcion;

    // Constructor de la clase para inicializar el objeto con todos sus datos obligatorios
    public Ejercicio(String codigo, String nombre, String tipo, int intensidad, String descripcion) {
        // Asigna el parámetro 'codigo' recibido al atributo correspondiente de la instancia
        this.codigo = codigo;
        // Asigna el parámetro 'nombre' recibido al atributo correspondiente de la instancia
        this.nombre = nombre;
        // Asigna el parámetro 'tipo' recibido al atributo correspondiente de la instancia
        this.tipo = tipo;
        // Asigna el parámetro 'intensidad' recibido al atributo correspondiente de la instancia
        this.intensidad = intensidad;
        // Asigna el parámetro 'descripcion' recibido al atributo correspondiente de la instancia
        this.descripcion = descripcion;
    }

    // Método Getter público para permitir el acceso controlado al atributo código
    public String getCodigo() { return codigo; }
    // Método Getter público para permitir el acceso controlado al atributo nombre
    public String getNombre() { return nombre; }
    // Método Getter público para permitir el acceso controlado al atributo tipo
    public String getTipo() { return tipo; }
    // Método Getter público para permitir el acceso controlado al atributo intensidad
    public int getIntensidad() { return intensidad; }
    // Método Getter público para permitir el acceso controlado al atributo descripción
    public String getDescripcion() { return descripcion; }
}