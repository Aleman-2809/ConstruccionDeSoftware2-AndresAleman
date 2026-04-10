package app.application.ports.out;

import app.domain.model.CuentaBancaria;
import java.util.Optional;

public interface CuentaRepositoryPort {
    Optional<CuentaBancaria> buscarPorNumero(String numero);
    void guardar(CuentaBancaria cuenta);
}