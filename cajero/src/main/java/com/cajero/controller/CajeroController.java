package com.cajero.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cajero.modelo.Cajero;
import com.cajero.service.ICajeroService;

import lombok.AllArgsConstructor;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@CrossOrigin(origins="*", maxAge = 3600) //para que encuentre al front
@RestController
@RequestMapping({"api/v1/cajero"})
@AllArgsConstructor
public class CajeroController {
	
	private final ICajeroService service;
	
	@PostMapping("/retirar")
	public ResponseEntity<?> retirarDinero(@RequestParam double monto) {
		Map<Double, Integer> respuesta = service.retirarDinero(monto);
		return ResponseEntity.ok(respuesta);
	}
	
	@GetMapping("/saldo")
	public Double saldo() {
		return service.obtenerSaldo();
	}
	
	@GetMapping("/dinero")
	public List<Cajero> obtenerDinero(){
		return service.obtenerDinero();
	}
	

}
