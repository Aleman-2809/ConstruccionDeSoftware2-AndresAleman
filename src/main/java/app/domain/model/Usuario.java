package app.domain.model;

public class Usuario {

    private int id;
    private String nombre;
    private String identificacion;
    private String correo;
    private String telefono;
    private String rol;
    private String estado;

    public Usuario(int id, String nombre, String identificacion) {
        this.id = id;
        this.nombre = nombre;
        this.identificacion = identificacion;
    }
}