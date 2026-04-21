package com.mx.HABITACIONES.dto;

import com.mx.HABITACIONES.entity.EstadoHabitaciones;
import com.mx.HABITACIONES.entity.TipoHabitaciones;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class HabitacionesRequestDTO {
	
	 @NotNull
	    private Integer numeroHabitacion;

	    @NotNull
	    private TipoHabitaciones tipoHabitacion;

	    @Positive
	    private double precioPorNoche;

	    @Min(1)
	    private int capacidad;

	    @NotNull
	    private EstadoHabitaciones estado;

	    @Min(1)
	    private int piso;

	    private String descripcion;

}
