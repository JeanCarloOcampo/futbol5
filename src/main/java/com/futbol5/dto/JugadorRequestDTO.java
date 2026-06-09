package com.futbol5.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class JugadorRequestDTO {

    @NotBlank(message = "El nombre del jugador es obligatorio")
    private String nombre;

    @NotNull(message = "La potencia de tiro es obligatoria")
    @Positive(message = "La potencia de tiro debe ser mayor a 0")
    private Double potenciaTiro;

    @NotNull(message = "La velocidad es obligatoria")
    @Positive(message = "La velocidad debe ser mayor a 0")
    private Double velocidad;

    @NotNull(message = "Los pases son obligatorios")
    @Positive(message = "Los pases deben ser mayor a 0")
    private Integer pases;
}