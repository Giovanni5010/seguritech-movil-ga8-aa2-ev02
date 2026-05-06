package com.seguritech.app.modelo;

public class VisitaTecnica {

    private String cliente;
    private String motivo;
    private String detalle;
    private String observaciones;
    private String tecnico;
    private String fecha;

    public VisitaTecnica(String cliente, String motivo, String detalle, String observaciones, String tecnico, String fecha) {
        this.cliente = cliente;
        this.motivo = motivo;
        this.detalle = detalle;
        this.observaciones = observaciones;
        this.tecnico = tecnico;
        this.fecha = fecha;
    }

    public String getCliente() {
        return cliente;
    }

    public String getMotivo() {
        return motivo;
    }

    public String getDetalle() {
        return detalle;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public String getTecnico() {
        return tecnico;
    }

    public String getFecha() {
        return fecha;
    }
}