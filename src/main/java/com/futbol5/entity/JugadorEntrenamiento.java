package com.futbol5.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Entity
@Table(name = "jugador_entrenamiento")
@Data
public class JugadorEntrenamiento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @Column(name = "potencia_tiro", nullable = false)
    private Double potenciaTiro;

    @NotNull
    @Column(name = "velocidad", nullable = false)
    private Double velocidad;

    @NotNull
    @Column(name = "pases", nullable = false)
    private Integer pases;

    @Column(name = "resultado")
    private Double resultado;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "jugador_id")
    private Jugador jugador;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "entrenamiento_id")
    private Entrenamiento entrenamiento;
}