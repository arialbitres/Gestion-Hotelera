package com.gestionHotelera;
import java.util.ArrayList;

public class EmpleadoBuilder {
 private String nombre;
 private String apellido;
 private String DNI;
 private String cargo;
 private Double salario;
 private ArrayList<String> reservas = new ArrayList<>();

 public EmpleadoBuilder nombre(String nombre) {
	    this.nombre = nombre;
	    return this;
	}

	public EmpleadoBuilder apellido(String apellido) {
	    this.apellido = apellido;
	    return this;
	}

	public EmpleadoBuilder dni(String dni) {
	    this.DNI = dni;
	    return this;
	}

	public EmpleadoBuilder cargo(String cargo) {
	    this.cargo = cargo;
	    return this;
	}

	public EmpleadoBuilder salario(Double salario) {
	    this.salario = salario;
	    return this;
	}

	public EmpleadoBuilder reserva(String reserva) {
	    this.reservas.add(reserva);
	    return this;
	}

	public EmpleadoBuilder reservas(ArrayList<String> reservas) {
	    this.reservas = reservas;
	    return this;
	}

 public Empleado build() {
     Empleado empleado = new Empleado(cargo, salario, reservas);
     // Ahora seteamos los atributos de Persona
     empleado.setNombre(nombre);
     empleado.setApellido(apellido);
     empleado.setDNI(DNI);
     return empleado;
 }
}
