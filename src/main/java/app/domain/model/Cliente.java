package app.domain.model;

public abstract class Cliente {

    protected String idIdentificacion;
    protected String correo;
    protected String telefono;
    protected String direccion;

    public Cliente(String idIdentificacion, String correo) {
        this.idIdentificacion = idIdentificacion;
        this.correo = correo;
    }
}