package app.domain.model;

import java.time.LocalDateTime;
import java.util.Map;

public class Bitacora {

    private String id;
    private String tipoOperacion;
    private LocalDateTime fecha;
    private int usuarioId;
    private Map<String, Object> detalle;

    public Bitacora(String id, String tipoOperacion, int usuarioId, Map<String, Object> detalle) {
        this.id = id;
        this.tipoOperacion = tipoOperacion;
        this.usuarioId = usuarioId;
        this.detalle = detalle;
        this.fecha = LocalDateTime.now();
    }
}