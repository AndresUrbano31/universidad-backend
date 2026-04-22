package com.universidad.application.dtos;
import com.universidad.domain.valueobjects.TipoSituacion;
public class NotificacionEmailDTO {
    private String nombreDestinatario;
    private String emailDestinatario;
    private String asunto;
    private String direccionCC;
    private String mensaje;
    private TipoSituacion tipoSituacion;
    public NotificacionEmailDTO(String nombreDestinatario, String emailDestinatario,
                                String asunto, String direccionCC,
                                String mensaje, TipoSituacion tipoSituacion) {
        this.nombreDestinatario = nombreDestinatario;
        this.emailDestinatario = emailDestinatario;
        this.asunto = asunto;
        this.direccionCC = direccionCC;
        this.mensaje = mensaje;
        this.tipoSituacion = tipoSituacion;
    }
    public String getNombreDestinatario() { return nombreDestinatario; }
    public String getEmailDestinatario()  { return emailDestinatario; }
    public String getAsunto()             { return asunto; }
    public String getDireccionCC()        { return direccionCC; }
    public String getMensaje()            { return mensaje; }
    public TipoSituacion getTipoSituacion() { return tipoSituacion; }
}