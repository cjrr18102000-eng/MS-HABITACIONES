package com.mx.HABITACIONES.service;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.mx.HABITACIONES.dto.HabitacionesRequestDTO;
import com.mx.HABITACIONES.dto.HabitacionesResponseDTO;
import com.mx.HABITACIONES.entity.EstadoHabitaciones;
import com.mx.HABITACIONES.entity.Habitaciones;
import com.mx.HABITACIONES.repository.IHabitacionesRepository;

@Service
public class HabitacionesService {

    private final IHabitacionesRepository repository;
    private final ModelMapper mapper;

    public HabitacionesService(IHabitacionesRepository repository, ModelMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    // GUARDAR
    public HabitacionesResponseDTO guardar(HabitacionesRequestDTO dto){

        Habitaciones habitacion = mapper.map(dto, Habitaciones.class);

       

        return mapper.map(repository.save(habitacion), HabitacionesResponseDTO.class);
    }

    // LISTAR
    public List<HabitacionesResponseDTO> listar(){
        return repository.findAll()
                .stream()
                .map(h -> mapper.map(h, HabitacionesResponseDTO.class))
                .toList();
    }

    //  BUSCAR POR ID
    public HabitacionesResponseDTO buscarPorId(int id){
        Habitaciones habitacion = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Habitación no encontrada"));

        return mapper.map(habitacion, HabitacionesResponseDTO.class);
    }

    // EDITAR
    public HabitacionesResponseDTO editar(int id, HabitacionesRequestDTO dto){

        Habitaciones habitacion = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Habitación no encontrada"));

        habitacion.setNumeroHabitacion(dto.getNumeroHabitacion());
        habitacion.setTipoHabitacion(dto.getTipoHabitacion());
        habitacion.setPrecioPorNoche(dto.getPrecioPorNoche());
        habitacion.setCapacidad(dto.getCapacidad());
        habitacion.setPiso(dto.getPiso());
        habitacion.setDescripcion(dto.getDescripcion());
        habitacion.setEstado(dto.getEstado());

        return mapper.map(repository.save(habitacion), HabitacionesResponseDTO.class);
    }

    public HabitacionesResponseDTO cambiarEstado(int id, EstadoHabitaciones nuevoEstado) {

        Habitaciones habitacion = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Habitación no encontrada"));

        EstadoHabitaciones actual = habitacion.getEstado();

        
        if (actual == nuevoEstado) {
            return mapper.map(habitacion, HabitacionesResponseDTO.class);
        }

        switch (actual) {

            case DISPONIBLE:
                if (nuevoEstado != EstadoHabitaciones.OCUPADA &&
                    nuevoEstado != EstadoHabitaciones.MANTENIMIENTO) {
                    throw new RuntimeException("Transición inválida");
                }
                break;

            case OCUPADA:
                if (nuevoEstado != EstadoHabitaciones.DISPONIBLE &&
                    nuevoEstado != EstadoHabitaciones.MANTENIMIENTO) {
                    throw new RuntimeException("Transición inválida");
                }
                break;

            case MANTENIMIENTO:
                if (nuevoEstado != EstadoHabitaciones.DISPONIBLE) {
                    throw new RuntimeException("Transición inválida");
                }
                break;
        }

        habitacion.setEstado(nuevoEstado);

        return mapper.map(repository.save(habitacion), HabitacionesResponseDTO.class);
    }
    public void eliminar(int id){
        Habitaciones habitacion = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Habitación no encontrada"));

        repository.delete(habitacion);
    }

}
