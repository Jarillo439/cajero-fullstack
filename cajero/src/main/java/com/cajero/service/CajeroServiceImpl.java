package com.cajero.service;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;


import org.springframework.stereotype.Service;

import com.cajero.modelo.Cajero;
import com.cajero.repository.ICajeroRepository;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class CajeroServiceImpl implements ICajeroService {
	
	private final ICajeroRepository repository;

	@Override
	@Transactional
	public Map<Double, Integer> retirarDinero(double monto) {
		List<Cajero> lista = repository.findAll();
		
		//ordenamos de mayor a menor el tipo de billete 1000 500 200 ....
		lista.sort((a,b) -> Double.compare(b.getValor(), a.getValor())) ;
		
		Map<Double, Integer> resultado = new LinkedHashMap<>();
		
		double restante = monto;
		
		for (Cajero c : lista) {
			int cantidadDisponible = c.getCantidad();
			double valor = c.getValor();
			
			int cantidadUsar = (int) (restante / valor);
			
			if (cantidadUsar>0) {
				if (cantidadUsar> cantidadDisponible) {
					cantidadUsar = cantidadDisponible;
				}
				restante -= cantidadUsar * valor;
				
				if (cantidadUsar>0) {
					resultado.put(valor, cantidadUsar);
					c.setCantidad(cantidadDisponible - cantidadUsar);
					
				}
						
			}
			
			
		}
		
		if (restante > 0) {
			throw new RuntimeException("no se puede guardar el monto exacto");
		}
		
		repository.saveAll(lista);
		
		return resultado;
		
	}

	@Override
	public Double obtenerSaldo() {
		return repository.findAll()
				.stream()
				.mapToDouble(d -> d.getCantidad() * d.getValor())
				.sum();
	}

	@Override
	public List<Cajero> obtenerDinero() {
		return repository.findAll();
	}

}
