package com.gestionHotelera;

public class Huesped {
    private int nroReserva;
    private int puntuacion;
    private Habitacion habitacion;

    public Huesped(int nroReserva) {
        this.nroReserva = nroReserva;
    }

    public int getNroReserva() {
        return nroReserva;
    }

    public int getPuntuacion() {
        return puntuacion;
    }

    public void setPuntuacion(int puntuacion) {
        this.puntuacion = puntuacion;
    }

    public Habitacion getHabitacion() {
        return habitacion;
    }

    public void setHabitacion(Habitacion habitacion) {
        this.habitacion = habitacion;
    }
    
    // -> la puntuacion deberia quedar en hotel (luego se hace el porcentaje)
    public void puntuarHabitacion(int puntuacion) {
        if (habitacion != null) {
            habitacion.setCalificacion(puntuacion);
            this.puntuacion = puntuacion;
            System.out.println("El huesped puntuo su habitacion con " + puntuacion + " estrellas.");
        }
    }
}