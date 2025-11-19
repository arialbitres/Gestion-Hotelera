package com.gestionHotelera;

public class Habitacion {
    private TipoHabitacion tipo;
    private int calificacion;
    private boolean ocupada;
    private Huesped huesped;

    Habitacion(TipoHabitacion tipo) {
        this.tipo = tipo;
        this.ocupada = false;
    }

    public TipoHabitacion getTipo() {
        return tipo;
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