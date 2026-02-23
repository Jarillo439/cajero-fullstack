package com.cajero.modelo;



import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;


@Entity
@Table(name="CAJERO")
public class Cajero {

	@Id
	@Column(name = "ID")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	
	@Column(name = "TIPO")
	private String tipo;
	
	@Column(name = "VALOR")
	private double valor;
	
	@Column(name = "CANTIDAD")
	private int cantidad;  //stock 

	public Cajero() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Cajero(Integer id, String tipo, double valor, int cantidad) {
		super();
		this.id = id;
		this.tipo= tipo;
		this.valor = valor;
		this.cantidad = cantidad;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}
	
	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	public double getValor() {
		return valor;
	}

	public void setValor(double valor) {
		this.valor = valor;
	}

	public int getCantidad() {
		return cantidad;
	}

	public void setCantidad(int cantidad) {
		this.cantidad = cantidad;
	}
	
	
}
