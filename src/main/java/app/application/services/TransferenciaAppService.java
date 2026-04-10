package app.application.services;

import org.springframework.stereotype.Service;
import app.application.ports.in.RealizarTransferenciaUseCase;
import app.application.ports.out.CuentaRepositoryPort;
import app.domain.model.CuentaBancaria;
import app.domain.service.TransferenciaService;

@Service
public class TransferenciaAppService implements RealizarTransferenciaUseCase {

    private final CuentaRepositoryPort repository;
    private final TransferenciaService domainService;

    public TransferenciaAppService(CuentaRepositoryPort repository, TransferenciaService domainService) {
        this.repository = repository;
        this.domainService = domainService;
    }

    @Override
    public void ejecutar(String idOrigen, String idDestino, double monto) {
        CuentaBancaria origen = repository.buscarPorNumero(idOrigen)
                .orElseThrow(() -> new RuntimeException("Cuenta origen no encontrada"));
        CuentaBancaria destino = repository.buscarPorNumero(idDestino)
                .orElseThrow(() -> new RuntimeException("Cuenta destino no encontrada"));

        domainService.transferir(origen, destino, monto);

        repository.guardar(origen);
        repository.guardar(destino);
    }
}