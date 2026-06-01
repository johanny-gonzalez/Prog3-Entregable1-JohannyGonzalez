public class Materia {

    private String codigo;
    private String nombre;
    private int    creditos;

    public Materia(String codigo, String nombre, int creditos) {
        this.codigo   = codigo.toUpperCase();
        this.nombre   = nombre;
        this.creditos = creditos;
    }

    public String getCodigo()  { return codigo;   }
    public String getNombre()  { return nombre;   }
    public int    getCreditos(){ return creditos; }

    public void setCodigo(String codigo)   { this.codigo   = codigo.toUpperCase(); }
    public void setNombre(String nombre)   { this.nombre   = nombre;   }
    public void setCreditos(int creditos)  { this.creditos = creditos; }

    public void mostrarInformacion() {
        System.out.println("┌──────────────────────────────────────────┐");
        System.out.printf( "│  Código   : %-29s│%n", codigo);
        System.out.printf( "│  Materia  : %-29s│%n", nombre);
        System.out.printf( "│  Créditos : %-29s│%n", creditos);
        System.out.println("└──────────────────────────────────────────┘");
    }
}
