package com.futbol5.repository;

import com.futbol5.entity.JugadorEntrenamiento;
import com.futbol5.entity.Jugador;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface JugadorEntrenamientoRepository extends JpaRepository<JugadorEntrenamiento, Long> {
    List<JugadorEntrenamiento> findByJugador(Jugador jugador);
}