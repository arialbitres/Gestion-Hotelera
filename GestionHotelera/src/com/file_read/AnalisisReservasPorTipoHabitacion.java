package com.file_read;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.file_generator.GenerarArchivoReservas;

public class AnalisisReservasPorTipoHabitacion {

    public static void main(String[] args) {
        
        // ===================================================
        // PASO 1: Generar archivo de 5000 reservas
        // ===================================================
        // COMENTAR las siguientes 2 líneas si ya tienes el archivo y no quieres regenerarlo
        System.out.println("=== Generando archivo de 5000 reservas ===");
        GenerarArchivoReservas.main(args);
        
        
        // ===================================================
        // PASO 2: Analizar tipos de habitaciones
        // ===================================================
        // DESCOMENTAR esta línea si quieres analizar un archivo ya existente sin regenerarlo
        // analizarTiposHabitacion();
        
        // Si descomentaste la línea anterior, comenta esta:
        analizarTiposHabitacion();
    }
    
    /**
     * Método que analiza el archivo de reservas y muestra los tipos de habitación
     * más contratados, ordenados descendentemente por cantidad de reservas
     */
    public static void analizarTiposHabitacion() {
        String rutaArchivo = "reservas.txt";
        
        // Mapa para contar cantidad de reservas por tipo de habitación
        Map<String, Integer> reservasPorTipo = new HashMap<>();
        
        try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))) {
            String linea;
            int totalReservas = 0;
            
            while ((linea = br.readLine()) != null) {
                // Formato esperado: fecha, número de reserva, nombre huésped, tipo de habitación, nombre empleado
                String[] campos = linea.split(",");
                
                if (campos.length >= 4) {
                    // El tipo de habitación está en el índice 3 (cuarto campo)
                    String tipoHabitacion = campos[3].trim();
                    totalReservas++;
                    
                    // Acumular conteo para este tipo de habitación
                    reservasPorTipo.put(tipoHabitacion, 
                        reservasPorTipo.getOrDefault(tipoHabitacion, 0) + 1);
                }
            }
            
            System.out.println("\n=== ANALISIS DE TIPOS DE HABITACION ===");
            System.out.println("Total de reservas procesadas: " + totalReservas);
            System.out.println();
            
        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
            return;
        }
        
        // ===================================================
        // PASO 3: Ordenar por cantidad (descendente)
        // ===================================================
        
        // Convertir el mapa a una lista de entradas para poder ordenarla
        List<Map.Entry<String, Integer>> listaOrdenada = new ArrayList<>(reservasPorTipo.entrySet());
        
        // Ordenar descendentemente por cantidad de reservas
        Collections.sort(listaOrdenada, new Comparator<Map.Entry<String, Integer>>() {
            @Override
            public int compare(Map.Entry<String, Integer> e1, Map.Entry<String, Integer> e2) {
                // Orden descendente: el mayor primero
                return e2.getValue().compareTo(e1.getValue());
            }
        });
        
        // ===================================================
        // PASO 4: Mostrar resultados ordenados
        // ===================================================
        
        System.out.println("=== TIPOS DE HABITACION MAS CONTRATADOS ===");
        System.out.println("(Ordenados de mayor a menor cantidad de reservas)\n");
        
        int posicion = 1;
        for (Map.Entry<String, Integer> entry : listaOrdenada) {
            String tipo = entry.getKey();
            int cantidad = entry.getValue();
            
            // Calcular porcentaje
            double porcentaje = (cantidad * 100.0) / getTotalReservas(reservasPorTipo);
            
            System.out.printf("%d. %-15s : %4d reservas (%.2f%%)\n", 
                posicion, tipo.toUpperCase(), cantidad, porcentaje);
            posicion++;
        }
        
        System.out.println("\n" + "=".repeat(50));
        
        // Mostrar el tipo más popular
        if (!listaOrdenada.isEmpty()) {
            Map.Entry<String, Integer> masPopluar = listaOrdenada.get(0);
            System.out.println("\n🏆 Tipo de habitacion MAS POPULAR: " + 
                masPopluar.getKey().toUpperCase() + 
                " con " + masPopluar.getValue() + " reservas");
        }
    }
    
    /**
     * Método auxiliar para calcular el total de reservas
     */
    private static int getTotalReservas(Map<String, Integer> mapa) {
        int total = 0;
        for (int cantidad : mapa.values()) {
            total += cantidad;
        }
        return total;
    }
}
