package app.domain.model;

public class ClienteEmpresa extends Cliente {

    private String razonSocial;
    private String representanteLegal;

    public ClienteEmpresa(String id, String correo, String razonSocial) {
        super(id, correo);
        this.razonSocial = razonSocial;
    }
}