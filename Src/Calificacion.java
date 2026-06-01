public class Calificacion {

    private Materia materia;
    private double  nota;

    public Calificacion(Materia materia, double nota) {
        this.materia = materia;
        this.nota    = nota;
    }

    public Materia getMateria() { return materia; }
    public double  getNota()    { return nota;    }

    public void setNota(double nota) { this.nota = nota; }
}
