package app.infrastructure.adapters.out;

import app.application.ports.out.CuentaRepositoryPort;
import app.domain.model.CuentaBancaria;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Component
public class InMemoryCuentaAdapter implements CuentaRepositoryPort {

    private final Map<String, CuentaBancaria> baseDeDatosSimulada = new HashMap<>();

    @Override
    public Optional<CuentaBancaria> buscarPorNumero(String numero) {
        return Optional.ofNullable(baseDeDatosSimulada.get(numero));
    }

    @Override
    public void guardar(CuentaBancaria cuenta) {
        baseDeDatosSimulada.put(cuenta.getNumeroCuenta(), cuenta);
    }
}