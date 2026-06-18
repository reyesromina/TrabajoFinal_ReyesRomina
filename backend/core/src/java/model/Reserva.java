// Reserva.java (fragmento)
package model;

public class Reserva {
    private int id;
    private Usuario solicitante;
    private Usuario aprobador;
    private RecursoAcademico recurso;
    private EstadoReserva estado;   // antes era String

    public Reserva(int id, Usuario solicitante, RecursoAcademico recurso) {
        this.id = id;
        this.solicitante = solicitante;
        this.recurso = recurso;
        this.estado = EstadoReserva.PENDIENTE;   // toda reserva nace pendiente
    }

    public void aprobar(Usuario admin) {
        this.aprobador = admin;
        this.estado = EstadoReserva.APROBADA;
    }

    public void rechazar(Usuario admin) {
        this.aprobador = admin;
        this.estado = EstadoReserva.RECHAZADA;
    }

    public void cancelar() {
        this.estado = EstadoReserva.CANCELADA;
    }

    public EstadoReserva getEstado() { return estado; }
}