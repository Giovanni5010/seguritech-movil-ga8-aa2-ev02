package com.seguritech.app.modelo;

public class Cliente {

    private String nombre;
    private String identificacion;
    private String direccion;
    private String telefono;
    private String observaciones;

    public Cliente(String nombre, String identificacion, String direccion, String telefono, String observaciones) {
        this.nombre = nombre;
        this.identificacion = identificacion;
        this.direccion = direccion;
        this.telefono = telefono;
        this.observaciones = observaciones;
    }

    public String getNombre() {
        return nombre;
    }

    public String getIdentificacion() {
        return identificacion;
    }

    public String getDireccion() {
        return direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getObservaciones() {
        return observaciones;
    }
}