// EspacioFisico.java
package model;

public class EspacioFisico extends RecursoAcademico {
    private int capacidad;          // atributos PROPIOS del espacio
    private double area;
    private boolean equipoFijoEnCondiciones;

    public EspacioFisico(int id, String nombre, String escuelaAsociada,
                         int capacidad, double area) {
        super(id, nombre, escuelaAsociada);   // inicializa lo heredado
        this.capacidad = capacidad;
        this.area = area;
    }

    public int getCapacidad() { return capacidad; }
}