package com.file_read;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class AnalisisReservasPorMes {

    public static void main(String[] args) {
        String rutaArchivo = "reservas.txt";

        // Mapa para contar cantidad de reservas por mes
        Map<Integer, Integer> reservasPorMes = new HashMap<>();

        try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))) {
            String linea;

            while ((linea = br.readLine()) != null) {
                String[] campos = linea.split(",");
                if (campos.length >= 1) {
                    String fecha = campos[0].trim();

                    // Fecha esperada: YYYY-MM-DD → extraemos el mes
                    String[] partesFecha = fecha.split("-");
                    if (partesFecha.length == 3) {
                        try {
                            int mes = Integer.parseInt(partesFecha[1]);

                            // Acumular
                            if (reservasPorMes.containsKey(mes)) {
                                int actual = reservasPorMes.get(mes);
                                reservasPorMes.put(mes, actual + 1);
                            } else {
                                reservasPorMes.put(mes, 1);
                            }

                        } catch (NumberFormatException e) {
                            // ignorar fechas mal formadas
                        }
                    }
                }
            }

        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
            return;
        }

        // Determinar el mes con más reservas
        int mesMasReservas = -1;
        int maxReservas = 0;

        for (Map.Entry<Integer, Integer> entry : reservasPorMes.entrySet()) {
            int mes = entry.getKey();
            int cantidad = entry.getValue();
            if (cantidad > maxReservas) {
                maxReservas = cantidad;
                mesMasReservas = mes;
            }
        }

        // Mostrar resultados
        System.out.println("=== Cantidad de reservas por mes ===");
        for (int mes = 1; mes <= 12; mes++) {
            int cantidad = reservasPorMes.getOrDefault(mes, 0);
            System.out.println("Mes " + mes + ": " + cantidad + " reservas");
        }

        System.out.println("\nEl mes con mas reservas es: " + mesMasReservas +
                " con " + maxReservas + " reservas.");
    }
}