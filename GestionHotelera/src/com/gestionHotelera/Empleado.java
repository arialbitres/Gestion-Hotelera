package com.gestionHotelera;
import java.util.ArrayList;

public class Empleado extends Persona{
	
	private String cargo;
	private Double salario;
    ArrayList<String> reservas = new ArrayList<>();
	public String getCargo() {
		return cargo;
	}
	
	
	public Empleado(String cargo, Double salario, ArrayList<String> reservas) {
		super();
		this.cargo = cargo;
		this.salario = salario;
		this.reservas = reservas;
	}

	public Empleado(String nombre) {
		// TODO Auto-generated constructor stub
	}

	public Empleado(String string, String string2, String string3, String string4, double d) {
		// TODO Auto-generated constructor stub
	}


	public void setCargo(String cargo) {
		this.cargo = cargo;
	}
	public Double getSalario() {
		return salario;
	}
	public void setSalario(Double salario) {
		this.salario = salario;
	}
	public ArrayList<String> getReservas() {
		return reservas;
	}
	public void setReservas(ArrayList<String> reservas) {
		this.reservas = reservas;
	}

	
}
