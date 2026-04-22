package com.universidad.application.dtos;
import com.universidad.domain.valueobjects.TipoSituacion;
public class NotificacionAppDTO {
    private String nombreDestinatario;
    private String idDispositivo;
    private String tipoAlerta;
    private String mensaje;
    private TipoSituacion tipoSituacion;
    public NotificacionAppDTO(String nombreDestinatario, String idDispositivo,
                              String tipoAlerta, String mensaje,
                              TipoSituacion tipoSituacion) {
        this.nombreDestinatario = nombreDestinatario;
        this.idDispositivo = idDispositivo;
        this.tipoAlerta = tipoAlerta;
        this.mensaje = mensaje;
        this.tipoSituacion = tipoSituacion;
    }
    public String getNombreDestinatario()   { return nombreDestinatario; }
    public String getIdDispositivo()        { return idDispositivo; }
    public String getTipoAlerta()           { return tipoAlerta; }
    public String getMensaje()              { return mensaje; }
    public TipoSituacion getTipoSituacion() { return tipoSituacion; }
}