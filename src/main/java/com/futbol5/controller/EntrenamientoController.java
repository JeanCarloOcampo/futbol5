package com.futbol5.controller;

import com.futbol5.dto.*;
import com.futbol5.service.EntrenamientoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/entrenamientos")
@RequiredArgsConstructor
public class EntrenamientoController {

    private final EntrenamientoService entrenamientoService;

    // Endpoint 1 - Guardar entrenamiento
    @PostMapping("/guardar")
    public ResponseEntity<MessageResponseDTO> guardarEntrenamiento(
            @Valid @RequestBody EntrenamientoRequestDTO request) {
        try {
            MessageResponseDTO response = entrenamientoService.guardarEntrenamiento(request);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (Exception e) {
            MessageResponseDTO error = new MessageResponseDTO();
            error.setMessage("Error al guardar el entrenamiento: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
        }
    }

    // Endpoint 2 - Obtener titulares
    @GetMapping("/titulares")
    public ResponseEntity<Object> obtenerTitulares() {
        try {
            Object response = entrenamientoService.obtenerTitulares();
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            MessageResponseDTO error = new MessageResponseDTO();
            error.setMessage("Error al obtener los titulares: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
        }
    }
}