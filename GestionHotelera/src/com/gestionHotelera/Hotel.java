package com.gestionHotelera;

import java.util.ArrayList;
import java.util.List;

public class Hotel {
    private String nombre;
    private List<Habitacion> habitaciones;
    private List<Empleado> empleados;
    private static Hotel instancia;
    private List<Integer> puntuaciones = new ArrayList<>();

    private Hotel(String nombre) {
        this.nombre = nombre;
        habitaciones = new ArrayList<>();
        habitaciones.add(new Habitacion("Suite"));
        habitaciones.add(new Habitacion("Doble"));
        habitaciones.add(new Habitacion("Simple"));
        this.empleados = new ArrayList<>();
    }

    //singleton
    public static Hotel getInstancia() {
        if (instancia == null) {
            instancia = new Hotel("Sheraton");
        }
        return instancia;
    }

    public void agregarEmpleado(Empleado e) {
        empleados.add(e);
    }

    public void mostrarEmpleados() {
        System.out.println("Hotel: " + nombre);
        for (Empleado e : empleados) {
            System.out.println("- " + e.getNombre());
        }
    }

    public void mostrarHabitaciones() {
        System.out.println("Tipos de habitaciones disponibles:");
        for (Habitacion h : habitaciones) {
            System.out.println("- " + h.getNombre() + (h.isOcupada() ? " (Ocupada)" : " (Libre)"));
        }
    }

    public Habitacion reservarHabitacion(Huesped huesped) {
        for (Habitacion h : habitaciones) {
            if (!h.isOcupada()) {
                h.setHuesped(huesped);
                huesped.setHabitacion(h);
                System.out.println("Habitacion " + h.getNombre() + " reservada al huesped " + huesped.getNroReserva());
                return h;
            }
        }
        System.out.println("No hay habitaciones disponibles para reservar.");
        return null;
    }

    public void liberarHabitacion(Huesped huesped) {
        Habitacion hab = huesped.getHabitacion();
        if (hab != null) {
            hab.setHuesped(null);
            System.out.println("La habitacion " + hab.getNombre() + " ha sido liberada.");
        }
    }

    public void registrarPuntuacion(int puntuacion) {
        puntuaciones.add(puntuacion);
        System.out.println("Se registro una puntuacion de " + puntuacion + " para el hotel.");
    }

    public double promedioPuntuacion() {
        if (puntuaciones.isEmpty()) return 0;
        int suma = 0;
        for (int p : puntuaciones) suma += p;
        return (double) suma / puntuaciones.size();
    }
}