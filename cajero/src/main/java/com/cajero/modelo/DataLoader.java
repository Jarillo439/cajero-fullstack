package com.cajero.modelo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.cajero.repository.ICajeroRepository;



@Component
public class DataLoader implements CommandLineRunner {

	@Autowired
	private ICajeroRepository repository;
	
	
	@Override
	public void run(String... args) throws Exception {

		repository.deleteAll();

        repository.save(new Cajero(null, "Billete", 1000, 2));
        repository.save(new Cajero(null, "Billete", 500, 5));
        repository.save(new Cajero(null, "Billete", 200, 10));
        repository.save(new Cajero(null, "Billete", 100, 20));
        repository.save(new Cajero(null, "Billete", 50, 30));
        repository.save(new Cajero(null, "Billete", 20, 40));
        repository.save(new Cajero(null, "Moneda", 10, 50));
        repository.save(new Cajero(null, "Moneda", 5, 100));
        repository.save(new Cajero(null, "Moneda", 2, 200));
        repository.save(new Cajero(null, "Moneda", 1, 300));
        repository.save(new Cajero(null, "Moneda", 0.5, 100));
		
	}

}
