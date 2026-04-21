package com.mx.HABITACIONES.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.mx.HABITACIONES.dto.HabitacionesRequestDTO;
import com.mx.HABITACIONES.entity.EstadoHabitaciones;
import com.mx.HABITACIONES.service.HabitacionesService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("habitaciones")
public class HabitacionesControler {

    private final HabitacionesService service;

    public HabitacionesControler(HabitacionesService service) {
        this.service = service;
    }

    // GUARDAR
    @PostMapping
    public ResponseEntity<?> guardar(@Valid @RequestBody HabitacionesRequestDTO dto){
        return ResponseEntity.status(HttpStatus.CREATED).body(service.guardar(dto));
    }

    // LISTAR
    @GetMapping
    public ResponseEntity<?> listar(){
        return ResponseEntity.ok(service.listar());
    }

    // BUSCAR POR ID
    @GetMapping("/{id}")
    public ResponseEntity<?> buscar(@PathVariable int id){
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    // EDITAR
    @PutMapping("/{id}")
    public ResponseEntity<?> editar(@PathVariable int id,
                                    @Valid @RequestBody HabitacionesRequestDTO dto){
        return ResponseEntity.ok(service.editar(id, dto));
    }

    // CAMBIAR ESTADO 
    @PutMapping("/{id}/estado")
    public ResponseEntity<?> cambiarEstado(@PathVariable int id,
                                           @RequestParam EstadoHabitaciones estado){
        return ResponseEntity.ok(service.cambiarEstado(id, estado));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable int id){
        service.eliminar(id);
        return ResponseEntity.ok("Habitación eliminada correctamente");
    }

}
