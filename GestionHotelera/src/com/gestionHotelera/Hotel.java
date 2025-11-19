package com.gestionHotelera;

import java.util.ArrayList;
import java.util.List;

public class Hotel {
    private String nombre;
    private List<Habitacion> habitaciones;
    private List<Empleado> empleados;
    private static Hotel instancia;
    private List<Integer> puntuaciones = new ArrayList<>();
    private static int cantidadHotelesCadena = 0;

    private Hotel(String nombre) {
        this.nombre = nombre;
        habitaciones = new ArrayList<>();
        habitaciones.add(new Habitacion(TipoHabitacion.SUITE));
        habitaciones.add(new Habitacion(TipoHabitacion.DOBLE));
        habitaciones.add(new Habitacion(TipoHabitacion.SIMPLE));
        this.empleados = new ArrayList<>();
        cantidadHotelesCadena++; 
    }

    //singleton
    public static Hotel getInstancia(String nombre) {
        if (instancia == null) {
            instancia = new Hotel(nombre);
        }
        return instancia;
    }
    
    public static Hotel getInstancia() {
        return getInstancia("Hotel Sin Nombre");
    }

    public static int getCantidadHotelesCadena() {
        return cantidadHotelesCadena;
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
            System.out.println("- " + h.getTipo() + (h.isOcupada() ? " (Ocupada)" : " (Libre)"));
        }
    }

    public Habitacion reservarHabitacion(Huesped huesped) {
        for (Habitacion h : habitaciones) {
            if (!h.isOcupada()) {
                h.setHuesped(huesped);
                huesped.setHabitacion(h);
                System.out.println("Habitación " + h.getTipo() + " reservada al huésped " + huesped.getNroReserva());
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
            System.out.println("La habitacion " + hab.getTipo() + " ha sido liberada.");
        }
    }

    public void registrarPuntuacion(int puntuacion) {
        puntuaciones.add(puntuacion);
        System.out.println("Se registró una puntuación de " + puntuacion + " para el hotel.");
    }

    public double promedioPuntuacion() {
        if (puntuaciones.isEmpty()) return 0;
        int suma = 0;
        for (int p : puntuaciones) suma += p;
        return (double) suma / puntuaciones.size();
    }
    
    // método para destruir el hotel
    public void destruirHotel() {
        try {
            System.out.println("\n=== Destruyendo hotel ===");
            
            // Liberar todas las habitaciones
            for (Habitacion h : habitaciones) {
                if (h.getHuesped() != null) {
                    System.out.println("Liberando habitación " + h.getTipo());
                    h.setHuesped(null);
                }
            }
            
            // Composición: las habitaciones se destruyen con el hotel
            habitaciones.clear();
            System.out.println("Todas las habitaciones han sido destruidas (composición).");
            
            // Limpiar empleados
            empleados.clear();
            System.out.println("Empleados desvinculados del hotel.");
            
            // Limpiar puntuaciones
            puntuaciones.clear();
            
            System.out.println("Hotel '" + nombre + "' destruido exitosamente.");
            
        } catch (Exception e) {
            System.err.println("Error al destruir el hotel: " + e.getMessage());
        }
    }
    
    public String getNombre() {
        return nombre;
    }
}