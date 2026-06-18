// RecursoAcademico.java
package model;

public abstract class RecursoAcademico {
    protected int id;
    protected String nombre;
    protected int cantidadDisponible;
    protected String escuelaAsociada;
    protected EstadoRecurso estado;

    public RecursoAcademico(int id, String nombre, String escuelaAsociada) {
        this.id = id;
        this.nombre = nombre;
        this.escuelaAsociada = escuelaAsociada;
        this.estado = EstadoRecurso.DISPONIBLE;
    }

    public void darDeBaja() {
        this.estado = EstadoRecurso.DADO_DE_BAJA;
    }

    public boolean estaDisponible() {
        return estado == EstadoRecurso.DISPONIBLE;
    }

    public int getId() { return id; }
    public EstadoRecurso getEstado() { return estado; }
}