import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class SistemaAcademico {

    private static ArrayList<Estudiante> estudiantes = new ArrayList<>();
    private static ArrayList<Profesor>   profesores  = new ArrayList<>();
    private static ArrayList<Materia>    materias    = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion = -1;
        while (opcion != 10) {
            mostrarMenu();
            opcion = leerEnteroSeguro("Seleccione una opción: ");
            switch (opcion) {
                case 1  -> registrarEstudiante();
                case 2  -> registrarProfesor();
                case 3  -> registrarMateria();
                case 4  -> asignarMateriaAEstudiante();
                case 5  -> registrarCalificacion();
                case 6  -> buscarEstudiante();
                case 7  -> mostrarEstudiantes();
                case 8  -> mostrarMaterias();
                case 9  -> mostrarReportePromedios();
                case 10 -> salir();
                default -> System.out.println("⚠  Opción inválida. Ingrese un número del 1 al 10.\n");
            }
        }
    }

    private static void mostrarMenu() {
        System.out.println("====================================");
        System.out.println("   SISTEMA DE GESTIÓN ACADÉMICA");
        System.out.println("====================================");
        System.out.println("  1.  Registrar estudiante");
        System.out.println("  2.  Registrar profesor");
        System.out.println("  3.  Registrar materia");
        System.out.println("  4.  Asignar materia a estudiante");
        System.out.println("  5.  Registrar calificación");
        System.out.println("  6.  Buscar estudiante");
        System.out.println("  7.  Mostrar estudiantes");
        System.out.println("  8.  Mostrar materias");
        System.out.println("  9.  Reporte de promedios");
        System.out.println("  10. Salir");
        System.out.println("====================================");
    }

    private static void registrarEstudiante() {
        System.out.println("\n── REGISTRAR ESTUDIANTE ──");

        String matricula = "";
        while (matricula.isBlank()) {
            System.out.print("Matrícula: ");
            matricula = scanner.nextLine().trim();
            if (matricula.isBlank()) {
                System.out.println("⚠  La matrícula no puede estar vacía.");
            } else if (matriculaExiste(matricula)) {
                System.out.println("⚠  Ya existe un estudiante con esa matrícula.");
                matricula = "";
            }
        }

        String nombre = leerTextoObligatorio("Nombre: ");
        String apellido = leerTextoObligatorio("Apellido: ");

        int edad = 0;
        while (edad <= 0) {
            edad = leerEnteroSeguro("Edad: ");
            if (edad <= 0) System.out.println("⚠  La edad debe ser mayor a 0.");
        }

        String carrera = leerTextoObligatorio("Carrera: ");
        String fecha   = leerTextoObligatorio("Fecha de inscripción (dd/mm/aaaa): ");

        estudiantes.add(new Estudiante(matricula, nombre, apellido, edad, carrera, fecha));
        System.out.println("✔  Estudiante registrado con éxito.\n");
    }

    private static void registrarProfesor() {
        System.out.println("\n── REGISTRAR PROFESOR ──");

        String codigo = "";
        while (codigo.isBlank()) {
            System.out.print("Código: ");
            codigo = scanner.nextLine().trim();
            if (codigo.isBlank()) {
                System.out.println("⚠  El código no puede estar vacío.");
            } else if (codigoProfesorExiste(codigo)) {
                System.out.println("⚠  Ya existe un profesor con ese código.");
                codigo = "";
            }
        }

        String nombre       = leerTextoObligatorio("Nombre: ");
        String apellido     = leerTextoObligatorio("Apellido: ");
        String especialidad = leerTextoObligatorio("Especialidad: ");

        profesores.add(new Profesor(codigo, nombre, apellido, especialidad));
        System.out.println("✔  Profesor registrado con éxito.\n");
    }

    private static void registrarMateria() {
        System.out.println("\n── REGISTRAR MATERIA ──");

        String codigo = "";
        while (codigo.isBlank()) {
            System.out.print("Código: ");
            codigo = scanner.nextLine().trim();
            if (codigo.isBlank()) {
                System.out.println("⚠  El código no puede estar vacío.");
            } else if (codigoMateriaExiste(codigo)) {
                System.out.println("⚠  Ya existe una materia con ese código.");
                codigo = "";
            }
        }

        String nombre = leerTextoObligatorio("Nombre de la materia: ");

        int creditos = 0;
        while (creditos <= 0) {
            creditos = leerEnteroSeguro("Créditos: ");
            if (creditos <= 0) System.out.println("⚠  Los créditos deben ser mayor a 0.");
        }

        materias.add(new Materia(codigo, nombre, creditos));
        System.out.println("✔  Materia registrada con éxito.\n");
    }

    private static void asignarMateriaAEstudiante() {
        System.out.println("\n── ASIGNAR MATERIA A ESTUDIANTE ──");

        if (estudiantes.isEmpty()) { System.out.println("⚠  No hay estudiantes registrados.\n"); return; }
        if (materias.isEmpty())    { System.out.println("⚠  No hay materias registradas.\n");    return; }

        Estudiante est = buscarEstudiantePorMatricula();
        if (est == null) return;

        System.out.println("Materias disponibles:");
        for (int i = 0; i < materias.size(); i++) {
            System.out.printf("  %d. [%s] %s%n", i + 1, materias.get(i).getCodigo(), materias.get(i).getNombre());
        }

        int idx = 0;
        while (idx < 1 || idx > materias.size()) {
            idx = leerEnteroSeguro("Seleccione materia (número): ");
            if (idx < 1 || idx > materias.size()) System.out.println("⚠  Número inválido.");
        }

        Materia seleccionada = materias.get(idx - 1);

        for (Materia m : est.getMaterias()) {
            if (m.getCodigo().equals(seleccionada.getCodigo())) {
                System.out.println("⚠  El estudiante ya tiene asignada esa materia.\n");
                return;
            }
        }

        est.agregarMateria(seleccionada);
        System.out.printf("✔  Materia \"%s\" asignada a %s con éxito.%n%n",
                seleccionada.getNombre(), est.getNombreCompleto());
    }

    private static void registrarCalificacion() {
        System.out.println("\n── REGISTRAR CALIFICACIÓN ──");

        if (estudiantes.isEmpty()) { System.out.println("⚠  No hay estudiantes registrados.\n"); return; }

        Estudiante est = buscarEstudiantePorMatricula();
        if (est == null) return;

        if (est.getMaterias().isEmpty()) {
            System.out.println("⚠  El estudiante no tiene materias asignadas.\n");
            return;
        }

        System.out.println("Materias del estudiante:");
        for (int i = 0; i < est.getMaterias().size(); i++) {
            Materia m = est.getMaterias().get(i);
            System.out.printf("  %d. [%s] %s%n", i + 1, m.getCodigo(), m.getNombre());
        }

        int idx = 0;
        while (idx < 1 || idx > est.getMaterias().size()) {
            idx = leerEnteroSeguro("Seleccione materia (número): ");
            if (idx < 1 || idx > est.getMaterias().size()) System.out.println("⚠  Número inválido.");
        }

        Materia materia = est.getMaterias().get(idx - 1);

        double nota = -1;
        while (nota < 0 || nota > 100) {
            nota = leerDecimalSeguro("Calificación (0 - 100): ");
            if (nota < 0 || nota > 100) System.out.println("⚠  La nota debe estar entre 0 y 100.");
        }

        est.registrarCalificacion(materia, nota);
        System.out.printf("✔  Calificación %.1f registrada en %s para %s.%n%n",
                nota, materia.getNombre(), est.getNombreCompleto());
    }

    private static void buscarEstudiante() {
        System.out.println("\n── BUSCAR ESTUDIANTE ──");
        if (estudiantes.isEmpty()) { System.out.println("⚠  No hay estudiantes registrados.\n"); return; }

        System.out.println("  1. Buscar por matrícula");
        System.out.println("  2. Buscar por nombre");
        int op = leerEnteroSeguro("Opción: ");

        if (op == 1) {
            Estudiante e = buscarEstudiantePorMatricula();
            if (e != null) e.mostrarInformacion();
        } else if (op == 2) {
            System.out.print("Ingrese nombre o apellido: ");
            String texto = scanner.nextLine().trim().toLowerCase();
            boolean found = false;
            for (Estudiante e : estudiantes) {
                if (e.getNombreCompleto().toLowerCase().contains(texto)) {
                    e.mostrarInformacion();
                    found = true;
                }
            }
            if (!found) System.out.println("⚠  No se encontraron coincidencias.");
        } else {
            System.out.println("⚠  Opción inválida.");
        }
        System.out.println();
    }

    private static void mostrarEstudiantes() {
        System.out.println("\n── ESTUDIANTES REGISTRADOS ──");
        if (estudiantes.isEmpty()) { System.out.println("⚠  No hay estudiantes registrados.\n"); return; }
        System.out.println("Total: " + estudiantes.size() + "\n");
        for (Estudiante e : estudiantes) {
            e.mostrarInformacion();
            System.out.println();
        }
    }

    private static void mostrarMaterias() {
        System.out.println("\n── MATERIAS REGISTRADAS ──");
        if (materias.isEmpty()) { System.out.println("⚠  No hay materias registradas.\n"); return; }
        System.out.println("Total: " + materias.size() + "\n");
        for (Materia m : materias) {
            m.mostrarInformacion();
            System.out.println();
        }
    }

    private static void mostrarReportePromedios() {
        System.out.println("\n── REPORTE DE PROMEDIOS ──");
        if (estudiantes.isEmpty()) { System.out.println("⚠  No hay estudiantes registrados.\n"); return; }

        System.out.printf("%-12s %-25s %-10s %-10s%n", "Matrícula", "Nombre", "Promedio", "Estado");
        System.out.println("─".repeat(60));

        for (Estudiante e : estudiantes) {
            System.out.printf("%-12s %-25s %-10.2f %-10s%n",
                    e.getMatricula(),
                    e.getNombreCompleto(),
                    e.calcularPromedio(),
                    e.estadoAcademico());

            for (Calificacion c : e.getCalificaciones()) {
                System.out.printf("   ↳ %-30s %.1f%n",
                        c.getMateria().getNombre(), c.getNota());
            }
        }
        System.out.println();
    }

    private static void salir() {
        System.out.println("\n✔  Gracias por usar el Sistema de Gestión Académica.");
        System.out.println("   Cerrando sesión...\n");
        scanner.close();
    }

    private static Estudiante buscarEstudiantePorMatricula() {
        System.out.print("Ingrese la matrícula: ");
        String mat = scanner.nextLine().trim().toUpperCase();
        for (Estudiante e : estudiantes) {
            if (e.getMatricula().equals(mat)) return e;
        }
        System.out.println("⚠  No se encontró ningún estudiante con esa matrícula.\n");
        return null;
    }

    private static boolean matriculaExiste(String mat) {
        for (Estudiante e : estudiantes) if (e.getMatricula().equals(mat.toUpperCase())) return true;
        return false;
    }

    private static boolean codigoProfesorExiste(String cod) {
        for (Profesor p : profesores) if (p.getCodigo().equals(cod.toUpperCase())) return true;
        return false;
    }

    private static boolean codigoMateriaExiste(String cod) {
        for (Materia m : materias) if (m.getCodigo().equals(cod.toUpperCase())) return true;
        return false;
    }

    private static String leerTextoObligatorio(String mensaje) {
        String texto = "";
        while (texto.isBlank()) {
            System.out.print(mensaje);
            texto = scanner.nextLine().trim();
            if (texto.isBlank()) System.out.println("⚠  Este campo no puede estar vacío.");
        }
        return texto;
    }

    private static int leerEnteroSeguro(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                int val = scanner.nextInt();
                scanner.nextLine();
                return val;
            } catch (InputMismatchException e) {
                scanner.nextLine();
                System.out.println("⚠  Entrada inválida. Ingrese un número entero.");
            }
        }
    }

    private static double leerDecimalSeguro(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                double val = scanner.nextDouble();
                scanner.nextLine();
                return val;
            } catch (InputMismatchException e) {
                scanner.nextLine();
                System.out.println("⚠  Entrada inválida. Ingrese un número decimal.");
            }
        }
    }
}
