package com.futbol5.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.util.List;

@Data
public class EntrenamientoRequestDTO {

    @NotNull(message = "El número de entrenamiento es obligatorio")
    private Integer numeroEntrenamiento;

    @NotNull(message = "Debe incluir al menos un jugador")
    private List<JugadorRequestDTO> jugadores;
}