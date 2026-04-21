package com.mx.HABITACIONES.dto;

import com.mx.HABITACIONES.entity.EstadoHabitaciones;
import com.mx.HABITACIONES.entity.TipoHabitaciones;

import lombok.Data;

@Data
public class HabitacionesResponseDTO {

	 private int id;
	    private int numeroHabitacion;
	    private TipoHabitaciones tipoHabitacion;
	    private double precioPorNoche;
	    private int capacidad;
	    private EstadoHabitaciones estado;
	    private int piso;
	    private String descripcion;
	
}
