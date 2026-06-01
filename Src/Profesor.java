public class Profesor extends Persona {

    private String codigo;
    private String especialidad;

    public Profesor(String codigo, String nombre, String apellido, String especialidad) {
        super(nombre, apellido, 0);
        this.codigo       = codigo.toUpperCase();
        this.especialidad = especialidad;
    }

    public String getCodigo()       { return codigo;       }
    public String getEspecialidad() { return especialidad; }

    public void setCodigo(String codigo)             { this.codigo       = codigo.toUpperCase(); }
    public void setEspecialidad(String especialidad) { this.especialidad = especialidad;         }

    @Override
    public void mostrarInformacion() {
        System.out.println("┌──────────────────────────────────────────┐");
        System.out.printf( "│  Código       : %-26s│%n", codigo);
        System.out.printf( "│  Nombre       : %-26s│%n", getNombreCompleto());
        System.out.printf( "│  Especialidad : %-26s│%n", especialidad);
        System.out.println("└──────────────────────────────────────────┘");
    }
}

