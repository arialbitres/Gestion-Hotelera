package com.gestionHotelera;
import java.util.Date;

public class Reserva {
    private int nroReserva;
    private Date fechaEntrada;
    private Date fechaSalida;
    private double precioTotal;
    private Habitacion habitacion;
    private Huesped huesped;

    public Reserva(int nroReserva, Date fechaEntrada, Date fechaSalida, Habitacion habitacion, Huesped huesped) {
        this.nroReserva = nroReserva;
        this.fechaEntrada = fechaEntrada;
        this.fechaSalida = fechaSalida;
        this.habitacion = habitacion;
        this.huesped = huesped;
        this.precioTotal = calcularPrecio();
    }

    // CAMBIO: ahora usamos el enum para obtener el precio
    public double calcularPrecio() {
        if (habitacion == null || fechaEntrada == null || fechaSalida == null) {
            return 0;
        }
        long diferenciaMillis = fechaSalida.getTime() - fechaEntrada.getTime();
        int dias = (int) (diferenciaMillis / (1000 * 60 * 60 * 24));
        if (dias <= 0) dias = 1;

        // CAMBIO: usamos el precio del enum en lugar de switch
        double precioBase = habitacion.getTipo().getPrecioNoche();
        
        return dias * precioBase;
    }

    // huésped califica su habitación
    public void calificarHabitacion(int puntuacion) {
        if (habitacion != null) {
            habitacion.setCalificacion(puntuacion);
            System.out.println("El huésped calificó la habitación con " + puntuacion + " puntos.");
        }
    }

    // Simula el pago
    public void pagarReserva() {
        System.out.println("Reserva N°" + nroReserva + " pagada. Total: $" + precioTotal);
    }

    // Getters y Setters
    public int getNroReserva() {
        return nroReserva;
    }

    public void setNroReserva(int nroReserva) {
        this.nroReserva = nroReserva;
    }

    public Date getFechaEntrada() {
        return fechaEntrada;
    }

    public void setFechaEntrada(Date fechaEntrada) {
        this.fechaEntrada = fechaEntrada;
    }

    public Date getFechaSalida() {
        return fechaSalida;
    }

    public void setFechaSalida(Date fechaSalida) {
        this.fechaSalida = fechaSalida;
    }

    public double getPrecioTotal() {
        return precioTotal;
    }

    public Habitacion getHabitacion() {
        return habitacion;
    }

    public void setHabitacion(Habitacion habitacion) {
        this.habitacion = habitacion;
    }

    public Huesped getHuesped() {
        return huesped;
    }

    public void setHuesped(Huesped huesped) {
        this.huesped = huesped;
    }

    @Override
    public String toString() {
        return "Reserva N°" + nroReserva + " - Habitación: " + habitacion.getTipo() +
                " - Precio total: $" + precioTotal;
    }
}