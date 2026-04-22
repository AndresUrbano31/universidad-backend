package com.universidad.application.dtos;
import com.universidad.domain.valueobjects.TipoSituacion;
public class NotificacionSMSDTO {
    private String nombreDestinatario;
    private String telefonoDestinatario;
    private String operadora;
    private String mensaje;
    private TipoSituacion tipoSituacion;
    public NotificacionSMSDTO(String nombreDestinatario, String telefonoDestinatario,
                              String operadora, String mensaje,
                              TipoSituacion tipoSituacion) {
        this.nombreDestinatario = nombreDestinatario;
        this.telefonoDestinatario = telefonoDestinatario;
        this.operadora = operadora;
        this.mensaje = mensaje;
        this.tipoSituacion = tipoSituacion;
    }
    public String getNombreDestinatario()    { return nombreDestinatario; }
    public String getTelefonoDestinatario()  { return telefonoDestinatario; }
    public String getOperadora()             { return operadora; }
    public String getMensaje()               { return mensaje; }
    public TipoSituacion getTipoSituacion()  { return tipoSituacion; }
}