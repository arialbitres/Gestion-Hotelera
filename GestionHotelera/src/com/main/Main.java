package com.main;

import com.gestionHotelera.*;
import com.file_read.Reporte;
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
        //ejecutarAnalisisPorTipoHabitacion();
        
        // FUNCIONALIDAD 4: Ejecutar TODO en secuencia
         ejecutarTodo();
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
        
        String nombreHotel = "Sheraton Buenos Aires";
        
        // Inicialización del sistema
        FachadaHotel fachada = new FachadaHotel(); // Patrón Facade
        Hotel hotel = Hotel.getInstancia(nombreHotel); // Patrón Singleton
        
        System.out.println("=== INFORMACION DE LA CADENA ===");
        System.out.println("Cantidad de hoteles en la cadena: " + Hotel.getCantidadHotelesCadena());
        System.out.println("Hotel actual: " + hotel.getNombre());
        System.out.println();

        // Creación de empleados usando Builder 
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

        //agregacion - huespeddes testeo
        System.out.println("=== CREACION DE HUESPEDES (Agregacion: existen independientemente) ===");
        Huesped huesped1 = new Huesped("Juan", "Perez", "12345678", 101);
        Huesped huesped2 = new Huesped("Maria", "Gonzalez", "87654321", 102);
        Huesped huesped3 = new Huesped("Carlos", "Lopez", "11223344", 103);
        Huesped huesped4 = new Huesped("Ana", "Martinez", "55667788", 104);
        Huesped huesped5 = new Huesped("Pedro", "Rodriguez", "99887766", 105);
        
        System.out.println("Huesped 1: " + huesped1.getNombre() + " " + huesped1.getApellido() + " (DNI: " + huesped1.getDNI() + ", Reserva: " + huesped1.getNroReserva() + ")");
        System.out.println("Huesped 2: " + huesped2.getNombre() + " " + huesped2.getApellido() + " (DNI: " + huesped2.getDNI() + ", Reserva: " + huesped2.getNroReserva() + ")");
        System.out.println("Huesped 3: " + huesped3.getNombre() + " " + huesped3.getApellido() + " (DNI: " + huesped3.getDNI() + ", Reserva: " + huesped3.getNroReserva() + ")");
        System.out.println("Huesped 4: " + huesped4.getNombre() + " " + huesped4.getApellido() + " (DNI: " + huesped4.getDNI() + ", Reserva: " + huesped4.getNroReserva() + ")");
        System.out.println("Huesped 5: " + huesped5.getNombre() + " " + huesped5.getApellido() + " (DNI: " + huesped5.getDNI() + ", Reserva: " + huesped5.getNroReserva() + ")");
        System.out.println();
        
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
        
        // Finalización de estadía con puntuación
        System.out.println("\n=== Finalizando estadia ===");
        fachada.puntuarYFinalizarEstadia(huesped1, 5);

        // Mostrar estado actualizado del hotel
        System.out.println("\n=== Estado del hotel tras la estadia ===");
        fachada.mostrarInfoHotel();
        
        // Creación y gestión de una reserva 
        System.out.println("\n=== Gestion de reserva ===");
        Date fechaEntrada = new Date();
        Date fechaSalida = new Date(System.currentTimeMillis() + 2 * 24 * 60 * 60 * 1000); // +2 días

        Reserva reserva = new Reserva(
                1,
                fechaEntrada,
                fechaSalida,
                habitacionAsignada,
                huesped1
        );

        System.out.println(reserva);
        reserva.pagarReserva();
        reserva.calificarHabitacion(5);
        
     // NUEVO: Demostración de AGREGACIÓN vs COMPOSICIÓN
        System.out.println("\n\n=== DEMOSTRACION: AGREGACION VS COMPOSICION ===");
        System.out.println("\nANTES DE DESTRUIR EL HOTEL:");
        System.out.println("- Huesped 1 existe: " + huesped1.getNombre() + " " + huesped1.getApellido());
        System.out.println("- Huesped 1 tiene habitacion asignada: " + (huesped1.getHabitacion() != null ? "Si (" + huesped1.getHabitacion().getTipo() + ")" : "No"));
        System.out.println("- Huesped 2 existe: " + huesped2.getNombre() + " " + huesped2.getApellido());
        System.out.println("- Huesped 3 existe: " + huesped3.getNombre() + " " + huesped3.getApellido());
        System.out.println("- Huesped 4 existe: " + huesped4.getNombre() + " " + huesped4.getApellido());
        System.out.println("- Huesped 5 existe: " + huesped5.getNombre() + " " + huesped5.getApellido());
        
        // Destruir el hotel
        hotel.destruirHotel();
        
        System.out.println("\nDESPUES DE DESTRUIR EL HOTEL:");
        System.out.println("\n*** AGREGACION (Huesped-Hotel): Los huespedes SIGUEN EXISTIENDO ***");
        System.out.println("- Huesped 1 SIGUE existiendo: " + huesped1.getNombre() + " " + huesped1.getApellido() + " (DNI: " + huesped1.getDNI() + ")");
        System.out.println("- Huesped 1 habitacion liberada: " + (huesped1.getHabitacion() == null ? "Si (referencia a null)" : "No"));
        System.out.println("- Huesped 2 SIGUE existiendo: " + huesped2.getNombre() + " " + huesped2.getApellido());
        System.out.println("- Huesped 3 SIGUE existiendo: " + huesped3.getNombre() + " " + huesped3.getApellido());
        System.out.println("- Huesped 4 SIGUE existiendo: " + huesped4.getNombre() + " " + huesped4.getApellido());
        System.out.println("- Huesped 5 SIGUE existiendo: " + huesped5.getNombre() + " " + huesped5.getApellido());
        
        System.out.println("\n*** COMPOSICION (Habitacion-Hotel): Las habitaciones fueron DESTRUIDAS ***");
        System.out.println("- Las habitaciones NO pueden existir sin el hotel");
        System.out.println("- Al destruir el hotel, las habitaciones tambien se destruyeron");
        
        System.out.println("\n=== CONCLUSION ===");
        System.out.println("✓ AGREGACION: Los huespedes son entidades independientes");
        System.out.println("✓ COMPOSICION: Las habitaciones dependen del ciclo de vida del hotel");
        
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
        Reporte.main(new String[]{});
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