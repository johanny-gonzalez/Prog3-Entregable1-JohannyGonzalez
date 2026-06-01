import java.util.ArrayList;

public class Estudiante extends Persona {

    private String    matricula;
    private String    carrera;
    private String    fechaInscripcion;
    private ArrayList<Materia>      materias       = new ArrayList<>();
    private ArrayList<Calificacion> calificaciones = new ArrayList<>();

    public Estudiante(String matricula, String nombre, String apellido, int edad,
                      String carrera, String fechaInscripcion) {
        super(nombre, apellido, edad);
        this.matricula        = matricula.toUpperCase();
        this.carrera          = carrera;
        this.fechaInscripcion = fechaInscripcion;
    }

    public String    getMatricula()        { return matricula;        }
    public String    getCarrera()          { return carrera;          }
    public String    getFechaInscripcion() { return fechaInscripcion; }
    public ArrayList<Materia>      getMaterias()       { return materias;       }
    public ArrayList<Calificacion> getCalificaciones() { return calificaciones; }

    public void setMatricula(String matricula)               { this.matricula        = matricula.toUpperCase(); }
    public void setCarrera(String carrera)                   { this.carrera          = carrera;          }
    public void setFechaInscripcion(String fechaInscripcion) { this.fechaInscripcion = fechaInscripcion; }

    public void agregarMateria(Materia m) {
        materias.add(m);
    }

    public void registrarCalificacion(Materia m, double nota) {
        for (Calificacion c : calificaciones) {
            if (c.getMateria().getCodigo().equals(m.getCodigo())) {
                c.setNota(nota);
                return;
            }
        }
        calificaciones.add(new Calificacion(m, nota));
    }

    public double calcularPromedio() {
        if (calificaciones.isEmpty()) return 0;
        double suma = 0;
        for (Calificacion c : calificaciones) suma += c.getNota();
        return Math.round((suma / calificaciones.size()) * 100.0) / 100.0;
    }

    public String estadoAcademico() {
        return calcularPromedio() >= 60 ? "Aprobado" : "Reprobado";
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("┌──────────────────────────────────────────┐");
        System.out.printf( "│  Matrícula : %-29s│%n", matricula);
        System.out.printf( "│  Nombre    : %-29s│%n", getNombreCompleto());
        System.out.printf( "│  Edad      : %-29s│%n", getEdad() + " años");
        System.out.printf( "│  Carrera   : %-29s│%n", carrera);
        System.out.printf( "│  Inscripción: %-28s│%n", fechaInscripcion);
        System.out.printf( "│  Materias  : %-29s│%n", materias.size());
        System.out.println("└──────────────────────────────────────────┘");
    }
}
