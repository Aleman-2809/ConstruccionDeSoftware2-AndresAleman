package app.domain.model;

import app.domain.enums.EstadoTransferencia;
import java.time.LocalDateTime;

public class Transferencia {

    private int id;
    private CuentaBancaria origen;
    private CuentaBancaria destino;
    private double monto;
    private EstadoTransferencia estado;
    private LocalDateTime fecha;

    public Transferencia(int id, CuentaBancaria origen, CuentaBancaria destino, double monto) {
        this.id = id;
        this.origen = origen;
        this.destino = destino;
        this.monto = monto;
        this.estado = EstadoTransferencia.PENDIENTE;
        this.fecha = LocalDateTime.now();
    }

    public void ejecutar() {
        if (monto <= 0) {
            throw new RuntimeException("Monto inválido");
        }

        origen.retirar(monto);
        destino.depositar(monto);
        estado = EstadoTransferencia.EJECUTADA;
    }
}