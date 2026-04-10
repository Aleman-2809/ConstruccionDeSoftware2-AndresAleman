package app.domain.service;

import app.domain.model.CuentaBancaria;
import org.springframework.stereotype.Service; 

@Service 
public class TransferenciaService {

    public void transferir(CuentaBancaria origen, CuentaBancaria destino, double monto) {
        origen.retirar(monto);
        destino.depositar(monto);
    }
}