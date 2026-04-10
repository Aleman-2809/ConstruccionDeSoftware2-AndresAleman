package app.domain.model;

import java.time.LocalDate;

public class ClientePersonaNatural extends Cliente {

    private String nombreCompleto;
    private LocalDate fechaNacimiento;

    public ClientePersonaNatural(String id, String correo, String nombreCompleto) {
        super(id, correo);
        this.nombreCompleto = nombreCompleto;
    }
}