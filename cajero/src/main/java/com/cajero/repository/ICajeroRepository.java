package com.cajero.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cajero.modelo.Cajero;

public interface ICajeroRepository extends JpaRepository<Cajero, Integer> {

}
