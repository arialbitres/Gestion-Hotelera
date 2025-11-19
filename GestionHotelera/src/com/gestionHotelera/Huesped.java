package com.gestionHotelera;

public class Huesped extends Persona{
    private int nroReserva;
    private int puntuacion;
    private Habitacion habitacion;

    public Huesped(String nombre, String apellido, String dni, int nroReserva) {
        super(); 
        this.setNombre(nombre);
        this.setApellido(apellido);
        this.setDNI(dni);
        this.nroReserva = nroReserva;
    }
    
    public Huesped(int nroReserva) {
        super();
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
    
    public void puntuarHabitacion(int puntuacion) {
        if (habitacion != null) {
            habitacion.setCalificacion(puntuacion);
            this.puntuacion = puntuacion;
            System.out.println("El huésped puntuó su habitación con " + puntuacion + " estrellas.");
        }
    }
}

