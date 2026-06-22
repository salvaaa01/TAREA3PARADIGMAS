package TAREA3PARADIGV2;

import java.util.List;
import java.util.Scanner;

record Estudiante(String nombre, String curso, double nota) {}
/* 
lo coloque profe como para que se vea bonito
 @author Agustin
*/

public class CentroApoyo {
    public static void main(String[] args) {
        List<Estudiante> estudiantes = List.of( /*aqui se crea la lista de estudiante con su nombre, curso y notas*/
    new Estudiante("Agustin", "Paradigma de la programacion", 6.0),
    new Estudiante("Salvador", "Analisis y diseño de algoritmos", 4.0),
    new Estudiante("Jorge", "Sistema y ecucaciones difireneciales", 3.8),
    new Estudiante("Jhon", "Algoritmo y estructura de datos", 5.5),
    new Estudiante("Maria", "Metodos cuantitativos", 6.5),
    new Estudiante("Sofia", "Electricidad y magnetismo", 4.5),
    new Estudiante("Camila", "Ingles 2", 2.0)
);
        menu(estudiantes); /*aqui se llama al menu para que se ejecute el programa*/
    }
    /*lo que esta aqui es para verificar si un estudiante pertenece a un curso especifico*/
    public static boolean perteneceACurso(List<Estudiante> lista, String nombreBuscado, String cursoBuscado) {
        return lista.stream()
                .filter(e -> e.nombre().equalsIgnoreCase(nombreBuscado))
                .filter(e -> e.curso().equalsIgnoreCase(cursoBuscado))
                .findFirst()
                .isPresent();
    }
    /*esto es para determinar si el estudiante esta aprobado o no*/
    public static boolean estaAprobado(List<Estudiante> lista, String nombreBuscado) {
        return lista.stream()
                .filter(e -> e.nombre().equalsIgnoreCase(nombreBuscado))
                .anyMatch(e -> e.nota() >= 4.0);
    }
    /*y lo que esta aqui se refleja en la consola pidiendo pidiendo el nombre del estudiante y muestra su nota junto su estado actual (lo busca mediante stream)*/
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
    /*con esto le preguntamos los datos al profe para probar el metodo perteneceACurso*/
    public static void consultarPertenencia(Scanner scanner, List<Estudiante> lista) {
        System.out.print("Ingrese el nombre del estudiante: ");
        String nombre = scanner.nextLine();
        System.out.print("Ingrese el nombre del curso: ");
        String curso = scanner.nextLine();
        
        boolean pertenece = perteneceACurso(lista, nombre, curso);
        if (pertenece) {
            System.out.println("-> Confirmado: El estudiante pertenece a ese curso.");
        } else {
            System.out.println("-> Alerta: El estudiante NO está inscrito en ese curso o está mal escrito.");
        }
    }
    /*con esto probamos de forma rapida el metodo de aprobacion que devuelve true/false*/
    public static void consultarAprobacionRapida(Scanner scanner, List<Estudiante> lista) {
        System.out.print("Ingrese el nombre del estudiante a verificar: ");
        String nombre = scanner.nextLine();
        
        // Primero vemos si el alumno existe en la lista
        boolean existe = lista.stream().anyMatch(e -> e.nombre().equalsIgnoreCase(nombre));
        
        if (existe) {
            boolean aprobado = estaAprobado(lista, nombre);
            System.out.println("-> ¿Está aprobado? (Módulo booleano): " + aprobado);
        } else {
            System.out.println("Error: Estudiante no encontrado en el sistema.");
        }
    }
    /*esto es para una calculadora sencilla que pide 2 numeros y una operacion sencilla*/
    public static void calculadora(Scanner scanner) {
        System.out.print("Ingrese el primer número: ");
        double num1 = scanner.nextDouble();
        System.out.print("Ingrese el segundo número: ");
        double num2 = scanner.nextDouble();
        System.out.print("Ingrese la operación (+, -, *, /): ");
        String operacion = scanner.next();
        scanner.nextLine(); //aqui se limpia el buffer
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
    /*aqui muestra el menu principal y ejecuta las opciones que ingresamos*/
    public static void menu(List<Estudiante> estudiantes) {
        Scanner scanner = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n=== CENTRO DE APOYO ACADÉMICO ===");
            System.out.println("1. Consultar estado general de un estudiante");
            System.out.println("2. Verificar si pertenece a un curso específico");
            System.out.println("3. Verificar aprobación rápida (Módulo Booleano)");
            System.out.println("4. Calculadora");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = scanner.nextInt();
            scanner.nextLine(); //aqui se limpia el buffer despues de leer entero
            switch (opcion) {
                case 1:
                    mostrarEstadoEstudiante(scanner, estudiantes);
                    break;
                case 2:
                    consultarPertenencia(scanner, estudiantes);
                    break;
                case 3:
                    consultarAprobacionRapida(scanner, estudiantes);
                    break;
                case 4:
                    calculadora(scanner);
                    break;
                case 5:
                    System.out.println("Saliendo del sistema...");
                    break;
                default:
                    System.out.println("Opción no válida. Intente nuevamente.");
            }
        } while (opcion != 5);
        scanner.close(); 
    }
}