import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

//Sistema Centro de Apoyo Académico Implementación usando Java Stream API

public class CentroApoyo {
    static Scanner scanner = new Scanner(System.in);
    static List<Estudiante> estudiantes = new ArrayList<>();
    public static void main(String[] args) {
        cargarEstudiantes();
        menu();
    }

    //Crea la base de conocimiento con 30 estudiantes.

    public static void cargarEstudiantes() {

        estudiantes.add(new Estudiante("Ana", "1A", 6.5));
        estudiantes.add(new Estudiante("Bruno", "1A", 3.8));
        estudiantes.add(new Estudiante("Carlos", "1A", 5.2));
        estudiantes.add(new Estudiante("Daniela", "1A", 4.1));
        estudiantes.add(new Estudiante("Eduardo", "1A", 2.9));


        estudiantes.add(new Estudiante("Fernanda", "1B", 6.8));
        estudiantes.add(new Estudiante("Gabriel", "1B", 3.5));
        estudiantes.add(new Estudiante("Hector", "1B", 4.7));
        estudiantes.add(new Estudiante("Isidora", "1B", 5.9));
        estudiantes.add(new Estudiante("Javiera", "1B", 3.2));


        estudiantes.add(new Estudiante("Kevin", "2A", 6.0));
        estudiantes.add(new Estudiante("Laura", "2A", 4.5));
        estudiantes.add(new Estudiante("Matias", "2A", 3.7));
        estudiantes.add(new Estudiante("Natalia", "2A", 5.4));
        estudiantes.add(new Estudiante("Oscar", "2A", 2.5));


        estudiantes.add(new Estudiante("Paula", "2B", 6.9));
        estudiantes.add(new Estudiante("Ricardo", "2B", 4.0));
        estudiantes.add(new Estudiante("Sofia", "2B", 3.9));
        estudiantes.add(new Estudiante("Tomas", "2B", 5.6));
        estudiantes.add(new Estudiante("Valentina", "2B", 6.3));


        estudiantes.add(new Estudiante("Andres", "3A", 3.0));
        estudiantes.add(new Estudiante("Beatriz", "3A", 5.1));
        estudiantes.add(new Estudiante("Cristobal", "3A", 4.8));
        estudiantes.add(new Estudiante("Diego", "3A", 6.7));
        estudiantes.add(new Estudiante("Elena", "3A", 2.7));


        estudiantes.add(new Estudiante("Felipe", "3B", 5.0));
        estudiantes.add(new Estudiante("Gabriela", "3B", 3.6));
        estudiantes.add(new Estudiante("Hugo", "3B", 4.4));
        estudiantes.add(new Estudiante("Ignacia", "3B", 6.2));
        estudiantes.add(new Estudiante("Jose", "3B", 3.1));
    }

    //Verifica si un estudiante pertenece a un curso.

    public static boolean perteneceACurso(String nombre, String curso) {
        return estudiantes.stream()
                .filter(e -> e.getNombre()
                        .equalsIgnoreCase(nombre))
                .anyMatch(e -> e.getCurso()
                        .equalsIgnoreCase(curso));
    }

    //Determina si el estudiante esta aprobado.

    public static boolean estaAprobado(String nombre) {
        return estudiantes.stream()
                .filter(e -> e.getNombre()
                        .equalsIgnoreCase(nombre))
                .anyMatch(e -> e.getNota() >= 4.0);
    }

    //Determina si el estudiante esta reprobado.

    public static boolean estaReprobado(String nombre) {
        return estudiantes.stream()
                .filter(e -> e.getNombre()
                        .equalsIgnoreCase(nombre))
                .anyMatch(e -> e.getNota() < 4.0);
    }

    //Consulta interactiva del estudiante.

    public static void mostrarEstadoEstudiante() {
        System.out.print("Ingrese nombre del estudiante: ");
        String nombre = scanner.nextLine();
        estudiantes.stream()
                .filter(e -> e.getNombre()
                        .equalsIgnoreCase(nombre))
                .findFirst()
                .ifPresentOrElse(
                        e -> {
                            System.out.println("\nNombre: "
                                    + e.getNombre());
                            System.out.println("Curso: "
                                    + e.getCurso());
                            System.out.println("Nota: "
                                    + e.getNota());
                            if(estaAprobado(nombre)) {
                                System.out.println("Estado: Aprobado");
                            } else {
                                System.out.println("Estado: Reprobado");
                            }
                        },
                        () -> System.out.println("Estudiante no encontrado")
                );
    }

    //Calculadora con operaciones basicas.

    public static void calculadora() {
        System.out.print("Ingrese primer numero: ");
        double numero1 = scanner.nextDouble();
        System.out.print("Ingrese segundo numero: ");
        double numero2 = scanner.nextDouble();
        scanner.nextLine();
        System.out.print("Ingrese operacion (+,-,*,/): ");
        String operacion = scanner.nextLine();
        switch(operacion) {
            case "+":
                System.out.println("Resultado: "
                        + (numero1 + numero2));
                break;
            case "-":
                System.out.println("Resultado: "
                        + (numero1 - numero2));
                break;
            case "*":
                System.out.println("Resultado: "
                        + (numero1 * numero2));
                break;
            case "/":
                if(numero2 != 0) {
                    System.out.println("Resultado: "
                            + (numero1 / numero2));
                } else {
                    System.out.println("No se puede dividir por cero");
                }
                break;
            default:
                System.out.println("Operacion invalida");
        }
    }

    //Menu principal del sistema.

    public static void menu() {
        int opcion;
        do {
            System.out.println("\n===== CENTRO DE APOYO =====");
            System.out.println("1. Consultar estado estudiante");
            System.out.println("2. Verificar pertenencia a curso");
            System.out.println("3. Calculadora");
            System.out.println("4. Salir");
            System.out.print("Seleccione opcion: ");
            opcion = scanner.nextInt();
            scanner.nextLine();
            switch(opcion) {
                case 1:
                    mostrarEstadoEstudiante();
                    break;
                case 2:
                    System.out.print("Nombre estudiante: ");
                    String nombre = scanner.nextLine();
                    System.out.print("Curso: ");
                    String curso = scanner.nextLine();
                    if(perteneceACurso(nombre,curso)) {
                        System.out.println(
                                "El estudiante pertenece al curso");
                    } else {
                        System.out.println(
                                "El estudiante no pertenece al curso");
                    }
                    break;
                case 3:
                    calculadora();
                    break;
                case 4:
                    System.out.println(
                            "Programa finalizado");
                    break;
                default:
                    System.out.println(
                            "Opcion incorrecta");
            }
        } while(opcion != 4);
    }
}

//Clase estudiante utilizada por el sistema.

class Estudiante {

    private String nombre;
    private String curso;
    private double nota;
    public Estudiante(String nombre, String curso, double nota) {
        this.nombre = nombre;
        this.curso = curso;
        this.nota = nota;
    }
    public String getNombre() {
        return nombre;
    }
    public String getCurso() {
        return curso;
    }
    public double getNota() {
        return nota;
    }
}