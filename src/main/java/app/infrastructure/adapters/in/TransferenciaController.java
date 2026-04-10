package app.infrastructure.adapters.in;

import app.application.ports.in.RealizarTransferenciaUseCase;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/transferencias")
public class TransferenciaController {

    private final RealizarTransferenciaUseCase transferenciaUseCase;

    public TransferenciaController(RealizarTransferenciaUseCase transferenciaUseCase) {
        this.transferenciaUseCase = transferenciaUseCase;
    }

    @PostMapping
    public String realizar(@RequestParam String origen, 
                           @RequestParam String destino, 
                           @RequestParam double monto) {
        try {
            transferenciaUseCase.ejecutar(origen, destino, monto);
            return "Transferencia exitosa entre " + origen + " y " + destino;
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }
}