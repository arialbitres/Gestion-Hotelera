package com.gestionHotelera;

public class Habitacion {
    private String nombre;
    private int calificacion;
    private boolean ocupada;
    private Huesped huesped;

    Habitacion(String nombre) {
        this.nombre = nombre;
        this.ocupada = false;
    }

    public String getNombre() {
        return nombre;
    }

    public int getCalificacion() {
        return calificacion;
    }

    public void setCalificacion(int calificacion) {
        this.calificacion = calificacion;
    }

    public boolean isOcupada() {
        return ocupada;
    }

    public void setOcupada(boolean ocupada) {
        this.ocupada = ocupada;
    }

    public Huesped getHuesped() {
        return huesped;
    }

    public void setHuesped(Huesped huesped) {
        this.huesped = huesped;
        this.ocupada = (huesped != null);
    }
}