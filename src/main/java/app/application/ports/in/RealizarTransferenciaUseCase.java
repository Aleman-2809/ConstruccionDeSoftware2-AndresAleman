package app.application.ports.in;

public interface RealizarTransferenciaUseCase {
    void ejecutar(String idOrigen, String idDestino, double monto);
}