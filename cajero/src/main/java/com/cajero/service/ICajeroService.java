package com.cajero.service;

import java.util.List;
import java.util.Map;

import com.cajero.modelo.Cajero;

public interface ICajeroService {
	Map<Double, Integer> retirarDinero(double monto);
	Double obtenerSaldo();
	List<Cajero> obtenerDinero();

}
