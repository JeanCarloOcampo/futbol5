package com.futbol5.repository;

import com.futbol5.entity.Entrenamiento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface EntrenamientoRepository extends JpaRepository<Entrenamiento, Long> {
    Optional<Entrenamiento> findByNumeroEntrenamiento(Integer numero);
}