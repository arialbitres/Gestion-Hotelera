package com.file_generator;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;

public class GenerarArchivoReservas {

    public static void main(String[] args) {
        String rutaArchivo = "reservas.txt";
        String[] tiposHabitacion = {"simple", "doble", "suite"};
        String[] nombres = {"Juan", "Ana", "Carlos", "Lucia", "Pedro", "Sofia", "Diego", "Laura", "Marcos", "Valentina"};
        String[] apellidos = {"Perez", "Gomez", "Lopez", "Diaz", "Fernandez", "Torres", "Ruiz", "Sosa", "Mendez", "Herrera"};
        Random random = new Random();

        try (FileWriter writer = new FileWriter(rutaArchivo)) {

            for (int i = 1; i <= 5000; i++) {
                // Generar fecha aleatoria dentro del año 2025
                int mes = 1 + random.nextInt(12);
                int dia = 1 + random.nextInt(28); // simplificamos a 28 días
                String fecha = String.format("2025-%02d-%02d", mes, dia);

                // Datos del huésped
                String nombreHuesped = nombres[random.nextInt(nombres.length)];
                String apellidoHuesped = apellidos[random.nextInt(apellidos.length)];
                int dni = 10000000 + random.nextInt(40000000);

                // Tipo de habitación
                String tipoHabitacion = tiposHabitacion[random.nextInt(tiposHabitacion.length)];

                // Número de reserva
                int numeroReserva = 1000 + i;

                // Formato: fecha, número de reserva, nombre huésped, tipo de habitación, nombre empleado
                String linea = fecha + ", " + numeroReserva + ", "
                        + nombreHuesped + " " + apellidoHuesped + " DNI " + dni + ", "
                        + tipoHabitacion + ", "
                        + "Miguel Torcuato" + "\n";

                writer.write(linea);
            }

            System.out.println("Archivo generado correctamente: " + rutaArchivo);

        } catch (IOException e) {
            System.out.println("Error al generar el archivo: " + e.getMessage());
        }
    }
}