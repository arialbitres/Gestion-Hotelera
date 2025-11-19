package com.gestionHotelera;

public enum TipoHabitacion {
    SIMPLE(70.0),
    DOBLE(100.0),
    SUITE(150.0);
    
    private double precioNoche;
    
    TipoHabitacion(double precioNoche) {
        this.precioNoche = precioNoche;
    }
    
    public double getPrecioNoche() {
        return precioNoche;
    }
  }