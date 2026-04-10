package app.domain.model;

import app.domain.enums.EstadoPrestamo;

public class Prestamo {

    private int id;
    private String clienteId;
    private double montoSolicitado;
    private double montoAprobado;
    private EstadoPrestamo estado;

    public Prestamo(int id, String clienteId, double montoSolicitado) {
        this.id = id;
        this.clienteId = clienteId;
        this.montoSolicitado = montoSolicitado;
        this.estado = EstadoPrestamo.EN_ESTUDIO;
    }

    public void aprobar(double monto) {
        this.montoAprobado = monto;
        this.estado = EstadoPrestamo.APROBADO;
    }

    public void rechazar() {
        this.estado = EstadoPrestamo.RECHAZADO;
    }
}