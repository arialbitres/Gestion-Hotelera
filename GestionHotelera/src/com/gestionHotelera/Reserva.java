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

    // Calcula el precio segun el tipo de habitacion y la cantidad de dias
    public double calcularPrecio() {
        if (habitacion == null || fechaEntrada == null || fechaSalida == null) {
            return 0;
        }
        long diferenciaMillis = fechaSalida.getTime() - fechaEntrada.getTime();
        int dias = (int) (diferenciaMillis / (1000 * 60 * 60 * 24));
        if (dias <= 0) dias = 1;

        double precioBase;
        switch (habitacion.getNombre().toLowerCase()) {
            case "suite":
                precioBase = 150.0;
                break;
            case "doble":
                precioBase = 100.0;
                break;
            default:
                precioBase = 70.0;
                break;
        }
        return dias * precioBase;
    }

    // hu�sped califica su habitaci�n
    public void calificarHabitacion(int puntuacion) {
        if (habitacion != null) {
            habitacion.setCalificacion(puntuacion);
            System.out.println("El huesped califico la habitacion con " + puntuacion + " puntos.");
        }
    }

    // Simula el pago
    public void pagarReserva() {
        System.out.println("Reserva Nro " + nroReserva + " pagada. Total: $" + precioTotal);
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
        return "Reserva Nro " + nroReserva + " - Habitacion: " + habitacion.getNombre() +
                " - Precio total: $" + precioTotal;
    }
}