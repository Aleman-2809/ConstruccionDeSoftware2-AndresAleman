package app.domain.model;

import app.domain.enums.EstadoCuenta;

public class CuentaBancaria {

    private String numeroCuenta;
    private String idTitular;
    private double saldo;
    private EstadoCuenta estado;

    public CuentaBancaria(String numeroCuenta, String idTitular) {
        this.numeroCuenta = numeroCuenta;
        this.idTitular = idTitular;
        this.estado = EstadoCuenta.ACTIVA;
        this.saldo = 0;
    }

    // --- MÉTODOS DE LÓGICA (Comportamiento) ---

    public void depositar(double monto) {
        if (monto <= 0) {
            throw new RuntimeException("Monto inválido");
        }
        saldo += monto;
    }

    public void retirar(double monto) {
        if (estado != EstadoCuenta.ACTIVA) {
            throw new RuntimeException("Cuenta no disponible");
        }
        if (saldo < monto) {
            throw new RuntimeException("Saldo insuficiente");
        }
        saldo -= monto;
    }

    // --- GETTERS (Necesarios para que los Adaptadores lean los datos) ---

    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public double getSaldo() {
        return saldo;
    }
    
    public String getIdTitular() {
        return idTitular;
    }

    public EstadoCuenta getEstado() {
        return estado;
    }
}