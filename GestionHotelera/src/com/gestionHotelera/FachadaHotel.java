package com.gestionHotelera;

public class FachadaHotel {
    private Hotel hotel = Hotel.getInstancia();

    // Reservar una habitación
    public void reservarHabitacion(Huesped huesped) {
        hotel.reservarHabitacion(huesped);
    }

    // Puntuar el hotel y liberar habitación
    public void puntuarYFinalizarEstadia(Huesped huesped, int puntuacion) {
        huesped.puntuarHabitacion(puntuacion);
        hotel.registrarPuntuacion(puntuacion);
        hotel.liberarHabitacion(huesped);
    }

    // Mostrar datos del hotel
    public void mostrarInfoHotel() {
        hotel.mostrarEmpleados();
        hotel.mostrarHabitaciones();
        System.out.println("Puntuación promedio del hotel: " + hotel.promedioPuntuacion());
    }
}