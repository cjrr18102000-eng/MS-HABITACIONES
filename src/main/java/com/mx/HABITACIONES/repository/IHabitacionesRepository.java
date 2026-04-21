package com.mx.HABITACIONES.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mx.HABITACIONES.entity.EstadoHabitaciones;
import com.mx.HABITACIONES.entity.Habitaciones;

public interface IHabitacionesRepository extends JpaRepository<Habitaciones, Integer> {
	
	List<Habitaciones> findByEstado(EstadoHabitaciones estado);
	
}
