package com.mx.HABITACIONES.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "MS_HABITACIONES")
@Data
public class Habitaciones {
	
	
	  @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private int id;

	    private int numeroHabitacion;

	    @Enumerated(EnumType.STRING)
	    private TipoHabitaciones tipoHabitacion;

	    private double precioPorNoche;

	    private int capacidad;

	    
	    @Enumerated(EnumType.STRING)
	    private EstadoHabitaciones estado;

	    private int piso;

	    private String descripcion;

}
