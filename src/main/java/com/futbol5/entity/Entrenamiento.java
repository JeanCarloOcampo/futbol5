package com.futbol5.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "entrenamientos")
@Data
public class Entrenamiento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "numero_entrenamiento", nullable = false)
    private Integer numeroEntrenamiento;

    @Column(name = "fecha")
    private LocalDateTime fecha;

    @OneToMany(mappedBy = "entrenamiento", cascade = CascadeType.ALL)
    private List<JugadorEntrenamiento> jugadores;
}