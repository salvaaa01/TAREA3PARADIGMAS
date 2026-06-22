import java.util.List;
import java.util.Scanner;

/**
 * Registro para almacenar los datos base del estudiante.
 */
record Estudiante(String nombre, String curso, double nota) {}

/**
 * Sistema de Centro de Apoyo Académico.
 * Implementación en Java funcional utilizando API Stream.
 * 
 * @author Agustín
 */
public class CentroApoyo {

    public static void main(String[] args) {
        
        List<Estudiante> estudiantes = List.of(
            new Estudiante("Agustín", "Análisis y Diseño de Algoritmos", 6.5),
            new Estudiante("Franklin", "Mecánica Automotriz", 4.0),
            new Estudiante("Michael", "Finanzas", 4.8),
            new Estudiante("Trevor", "Bases de Datos", 3.0),
            new Estudiante("Peter", "Física Moderna", 6.8),
            new Estudiante("Miles", "Redes", 5.0),
            new Estudiante("Gwen", "Cálculo III", 6.4),
            new Estudiante("Leon", "Derecho Penal", 5.8),
            new Estudiante("Claire", "Derecho Civil", 6.2),
            new Estudiante("Moira", "Ingeniería de Software", 5.2),
            new Estudiante("Lionel", "Educación Física", 7.0),
            new Estudiante("Cristiano", "Educación Física", 6.9),
            new Estudiante("Arturo", "Educación Física", 4.5),
            new Estudiante("Alexis", "Educación Física", 5.5),
            new Estudiante("Claudio", "Educación Física", 6.0),
            new Estudiante("Barry", "Sistemas Operativos", 3.5),
            new Estudiante("Luis", "Programación Orientada a Objetos", 3.8),
            new Estudiante("Ana", "Programación Funcional", 6.7),
            new Estudiante("Maria", "Estructura de Datos", 5.9),
            new Estudiante("Pedro", "Inteligencia Artificial", 4.2),
            new Estudiante("Sofia", "Derecho Romano", 6.1),
            new Estudiante("Camila", "Análisis de Datos", 5.4),
            new Estudiante("Javier", "Desarrollo Web", 4.9),
            new Estudiante("Diego", "Bases de Datos", 6.3),
            new Estudiante("Valentina", "Sistemas Operativos", 5.7),
            new Estudiante("Joaquin", "Redes", 3.9),
            new Estudiante("Matias", "Análisis y Diseño de Algoritmos", 4.1),
            new Estudiante("Isabella", "Ingeniería de Software", 6.6),
            new Estudiante("Martin", "Ciberseguridad", 5.3),
            new Estudiante("Carl", "Ingeniería Civil", 5.1)
        );

        menu(estudiantes);
        
    }

    /**
     * Verifica si un estudiante pertenece a un curso específico usando API Stream.
     * 
     * @param lista Lista de estudiantes en el sistema
     * @param nombreBuscado Nombre del estudiante a consultar
     * @param cursoBuscado Nombre del curso a verificar
     * @return true si el estudiante pertenece al curso, false en caso contrario
     */
    public static boolean perteneceACurso(List<Estudiante> lista, String nombreBuscado, String cursoBuscado) {
        return lista.stream()
                .filter(e -> e.nombre().equalsIgnoreCase(nombreBuscado))
                .filter(e -> e.curso().equalsIgnoreCase(cursoBuscado))
                .findFirst()
                .isPresent();
    }

    /**
     * Determina si el estudiante está aprobado (nota >= 4.0) usando API Stream.
     * 
     * @param lista Lista de estudiantes
     * @param nombreBuscado Nombre del estudiante a buscar
     * @return true si tiene al menos un registro aprobado
     */
    public static boolean estaAprobado(List<Estudiante> lista, String nombreBuscado) {
        return lista.stream()
                .filter(e -> e.nombre().equalsIgnoreCase(nombreBuscado))
                .anyMatch(e -> e.nota() >= 4.0);
    }

    /**
     * Determina si el estudiante está reprobado (nota < 4.0) usando API Stream.
     * 
     * @param lista Lista de estudiantes
     * @param nombreBuscado Nombre del estudiante a buscar
     * @return true si tiene al menos un registro reprobado
     */
    public static boolean estaReprobado(List<Estudiante> lista, String nombreBuscado) {
        return lista.stream()
                .filter(e -> e.nombre().equalsIgnoreCase(nombreBuscado))
                .anyMatch(e -> e.nota() < 4.0);
    }

    /**
     * Solicita por consola el nombre de un estudiante, lo busca mediante Stream
     * y muestra su nota junto con su estado académico.
     * 
     * @param scanner Objeto Scanner para leer la entrada del usuario
     * @param lista Lista de estudiantes cargada en memoria
     */
    public static void mostrarEstadoEstudiante(Scanner scanner, List<Estudiante> lista) {
        System.out.print("Ingrese el nombre del estudiante a buscar: ");
        String nombreBuscado = scanner.nextLine();

        lista.stream()
            .filter(e -> e.nombre().equalsIgnoreCase(nombreBuscado))
            .findFirst()
            .ifPresentOrElse(
                e -> {
                    System.out.println("-> Nota obtenida: " + e.nota());
                    if (e.nota() >= 4.0) {
                        System.out.println("-> Estado: Aprobado");
                    } else {
                        System.out.println("-> Estado: Reprobado");
                    }
                },
                () -> System.out.println("Error: Estudiante no encontrado en el sistema.")
            );
    }

    /**
     * Funcionalidad de calculadora sencilla que pide dos números y una operación básica.
     * 
     * @param scanner Objeto Scanner para leer los operandos y la operación
     */
    public static void calculadora(Scanner scanner) {
        System.out.print("Ingrese el primer número: ");
        double num1 = scanner.nextDouble();
        
        System.out.print("Ingrese el segundo número: ");
        double num2 = scanner.nextDouble();
        
        System.out.print("Ingrese la operación (+, -, *, /): ");
        String operacion = scanner.next();
        scanner.nextLine(); // Limpiar el buffer

        System.out.print("Resultado: ");
        switch (operacion) {
            case "+": System.out.println(num1 + num2); break;
            case "-": System.out.println(num1 - num2); break;
            case "*": System.out.println(num1 * num2); break;
            case "/": 
                if (num2 != 0) {
                    System.out.println(num1 / num2);
                } else {
                    System.out.println("No se puede dividir por cero.");
                }
                break;
            default: System.out.println("Operación no válida.");
        }
    }

    /**
     * Muestra el menú interactivo principal y gestiona las opciones ingresadas.
     * 
     * @param estudiantes Lista base de estudiantes para enviar a las consultas
     */
    public static void menu(List<Estudiante> estudiantes) {
        Scanner scanner = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n=== CENTRO DE APOYO ACADÉMICO ===");
            System.out.println("1. Consultar estado de un estudiante");
            System.out.println("2. Calculadora");
            System.out.println("3. Salir");
            System.out.print("Seleccione una opción: ");
            
            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1:
                    mostrarEstadoEstudiante(scanner, estudiantes);
                    break;
                case 2:
                    calculadora(scanner);
                    break;
                case 3:
                    System.out.println("Saliendo del sistema...");
                    break;
                default:
                    System.out.println("Opción no válida. Intente nuevamente.");
            }
        } while (opcion != 3);

        scanner.close(); 
    }
}