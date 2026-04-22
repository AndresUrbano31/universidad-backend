package com.universidad.domain.valueobjects;
public class Destinatario {
    private String nombre;
    private String email;
    private String telefono;
    private String idDispositivo;
    public Destinatario(String nombre, String email,
                        String telefono, String idDispositivo) {
        this.nombre = nombre;
        this.email = email;
        this.telefono = telefono;
        this.idDispositivo = idDispositivo;
    }
    public String getNombre() {
        return nombre;
    }
    public String getEmail() {
        return email;
    }
    public String getTelefono() {
        return telefono;
    }
    public String getIdDispositivo() {
        return idDispositivo;
    }
}