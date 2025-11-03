package com.main;

import com.gestionHotelera.*;
import com.file_read.AnalisisReservasPorMes;
import com.file_read.AnalisisReservasPorTipoHabitacion;
import java.util.Date;

/**
 * MAIN UNIFICADO - SISTEMA DE GESTIÓN HOTELERA
 * 
 * Este Main contiene todas las funcionalidades del sistema.
 * Para ejecutar una funcionalidad específica, simplemente comenta/descomenta
 * la sección correspondiente en el método main().
 */
public class Main {
    
    public static void main(String[] args) {
        
        // =====================================================
        // SELECCIONA QUÉ FUNCIONALIDAD EJECUTAR
        // Comenta (agrega //) a las que NO quieras ejecutar
        // =====================================================
        
        // FUNCIONALIDAD 1: Sistema Hotelero Básico (Gestión de reservas, empleados, huéspedes)
        //ejecutarSistemaHotelero();
        
        // FUNCIONALIDAD 2: Análisis de Reservas por MES (ejercicio anterior)
        //ejecutarAnalisisPorMes();
        
        // FUNCIONALIDAD 3: Análisis de Tipos de HABITACIÓN más contratados (ejercicio actual)
        ejecutarAnalisisPorTipoHabitacion();
        
        // FUNCIONALIDAD 4: Ejecutar TODO en secuencia
        // ejecutarTodo();
    }
    
    
    // =========================================================================
    // FUNCIONALIDAD 1: SISTEMA HOTELERO BÁSICO
    // =========================================================================
    /**
     * Ejecuta el sistema hotelero con todas sus funcionalidades:
     * - Patrón Singleton (Hotel único)
     * - Patrón Builder (construcción de Empleados)
     * - Patrón Facade (interfaz simplificada)
     * - Patrón Observer (notificaciones)
     * - Gestión de reservas, empleados y huéspedes
     */
    private static void ejecutarSistemaHotelero() {
        imprimirEncabezado("SISTEMA DE GESTION HOTELERA");
        
        // Inicialización del sistema
        FachadaHotel fachada = new FachadaHotel(); // Patrón Facade
        Hotel hotel = Hotel.getInstancia(); // Patrón Singleton

        // Creación de empleados usando Builder Pattern
        Empleado empleado1 = new EmpleadoBuilder()
                .nombre("Ari")
                .apellido("Albitres")
                .dni("94410609")
                .cargo("Administrativo")
                .salario(10000.0)
                .build();

        Empleado empleado2 = new EmpleadoBuilder()
                .nombre("Bel")
                .apellido("Sanchez")
                .dni("12345665")
                .cargo("Administrativo")
                .salario(10000.0)
                .build();

        hotel.agregarEmpleado(empleado1);
        hotel.agregarEmpleado(empleado2);

        Huesped huesped = new Huesped(101);
        
        // Reserva de habitación
        Habitacion habitacionAsignada = hotel.reservarHabitacion(huesped);
        if (habitacionAsignada == null) {
            System.out.println("No se pudo asignar una habitacion.");
            return;
        }

        // Mostrar estado inicial del hotel
        System.out.println("\n=== Estado inicial del hotel ===");
        fachada.mostrarInfoHotel();

        // Finalización de estadía con puntuación
        System.out.println("\n=== Finalizando estadia ===");
        fachada.puntuarYFinalizarEstadia(huesped, 5);

        // Mostrar estado actualizado del hotel
        System.out.println("\n=== Estado del hotel tras la estadia ===");
        fachada.mostrarInfoHotel();

        // Creación y gestión de una reserva formal
        System.out.println("\n=== Gestion de reserva formal ===");
        Date fechaEntrada = new Date();
        Date fechaSalida = new Date(System.currentTimeMillis() + 2 * 24 * 60 * 60 * 1000); // +2 días

        Reserva reserva = new Reserva(
                1,
                fechaEntrada,
                fechaSalida,
                habitacionAsignada,
                huesped
        );

        System.out.println(reserva);
        reserva.pagarReserva();
        reserva.calificarHabitacion(5);
        
        imprimirPieDePagina();
    }
    
    
    // =========================================================================
    // FUNCIONALIDAD 2: ANÁLISIS DE RESERVAS POR MES
    // =========================================================================
    /**
     * Analiza 5000 registros de reservas y determina cuál es el mes
     * con mayor cantidad de reservas.
     */
    private static void ejecutarAnalisisPorMes() {
        imprimirEncabezado("ANALISIS DE RESERVAS POR MES");
        AnalisisReservasPorMes.main(new String[]{});
        imprimirPieDePagina();
    }
    
    
    // =========================================================================
    // FUNCIONALIDAD 3: ANÁLISIS DE TIPOS DE HABITACIÓN MÁS CONTRATADOS
    // =========================================================================
    /**
     * Analiza 5000 registros de reservas y muestra los tipos de habitación
     * más contratados, ordenados descendentemente por cantidad de reservas.
     * 
     * Este es el EJERCICIO ACTUAL solicitado.
     */
    private static void ejecutarAnalisisPorTipoHabitacion() {
        imprimirEncabezado("ANALISIS DE TIPOS DE HABITACION MAS CONTRATADOS");
        AnalisisReservasPorTipoHabitacion.main(new String[]{});
        imprimirPieDePagina();
    }
    
    
    // =========================================================================
    // FUNCIONALIDAD 4: EJECUTAR TODO
    // =========================================================================
    /**
     * Ejecuta todas las funcionalidades en secuencia para una demostración completa.
     */
    private static void ejecutarTodo() {
        ejecutarSistemaHotelero();
        System.out.println("\n\n");
        ejecutarAnalisisPorMes();
        System.out.println("\n\n");
        ejecutarAnalisisPorTipoHabitacion();
    }
    
    
    // =========================================================================
    // MÉTODOS AUXILIARES
    // =========================================================================
    
    /**
     * Imprime un encabezado decorativo para mejor visualización
     */
    private static void imprimirEncabezado(String titulo) {
        String linea = "=".repeat(70);
        System.out.println("\n" + linea);
        System.out.println(centrarTexto(titulo, 70));
        System.out.println(linea + "\n");
    }
    
    /**
     * Imprime un pie de página decorativo
     */
    private static void imprimirPieDePagina() {
        System.out.println("\n" + "=".repeat(70));
        System.out.println(centrarTexto("FIN DE LA EJECUCION", 70));
        System.out.println("=".repeat(70) + "\n");
    }
    
    /**
     * Centra un texto en un ancho específico
     */
    private static String centrarTexto(String texto, int ancho) {
        int espacios = (ancho - texto.length()) / 2;
        return " ".repeat(Math.max(0, espacios)) + texto;
    }
}