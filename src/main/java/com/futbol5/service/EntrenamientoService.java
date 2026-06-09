package com.futbol5.service;

import com.futbol5.dto.*;
import com.futbol5.entity.*;
import com.futbol5.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;

@Service
@RequiredArgsConstructor
public class EntrenamientoService {

    private final EntrenamientoRepository entrenamientoRepository;
    private final JugadorRepository jugadorRepository;
    private final JugadorEntrenamientoRepository jugadorEntrenamientoRepository;

    // Endpoint 1 - Guardar entrenamiento
    public MessageResponseDTO guardarEntrenamiento(EntrenamientoRequestDTO request) {
        MessageResponseDTO response = new MessageResponseDTO();

        // Validar que el número de entrenamiento sea 1, 2 o 3
        if (request.getNumeroEntrenamiento() < 1 || request.getNumeroEntrenamiento() > 3) {
            response.setMessage("El número de entrenamiento debe ser 1, 2 o 3");
            return response;
        }

        // Validar que no exista ya ese entrenamiento
        Optional<Entrenamiento> existente = entrenamientoRepository
                .findByNumeroEntrenamiento(request.getNumeroEntrenamiento());
        if (existente.isPresent()) {
            response.setMessage("El entrenamiento #" + request.getNumeroEntrenamiento() + " ya fue registrado");
            return response;
        }

        // Crear el entrenamiento
        Entrenamiento entrenamiento = new Entrenamiento();
        entrenamiento.setNumeroEntrenamiento(request.getNumeroEntrenamiento());
        entrenamiento.setFecha(LocalDateTime.now());

        List<JugadorEntrenamiento> detalles = new ArrayList<>();

        for (JugadorRequestDTO jugadorReq : request.getJugadores()) {

            // Buscar el jugador o crearlo si no existe
            Optional<Jugador> jugadorOpt = jugadorRepository.findByNombre(jugadorReq.getNombre());
            Jugador jugador;
            if (jugadorOpt.isEmpty()) {
                jugador = new Jugador();
                jugador.setNombre(jugadorReq.getNombre());
                jugadorRepository.save(jugador);
            } else {
                jugador = jugadorOpt.get();
            }

            // Calcular resultado: potencia 20% + velocidad 30% + pases 50%
            double resultado = (jugadorReq.getPotenciaTiro() * 0.20)
                    + (jugadorReq.getVelocidad() * 0.30)
                    + (jugadorReq.getPases() * 0.50);

            JugadorEntrenamiento detalle = new JugadorEntrenamiento();
            detalle.setJugador(jugador);
            detalle.setPotenciaTiro(jugadorReq.getPotenciaTiro());
            detalle.setVelocidad(jugadorReq.getVelocidad());
            detalle.setPases(jugadorReq.getPases());
            detalle.setResultado(resultado);
            detalle.setEntrenamiento(entrenamiento);
            detalles.add(detalle);
        }

        entrenamiento.setJugadores(detalles);
        entrenamientoRepository.save(entrenamiento);

        response.setMessage("Entrenamiento #" + request.getNumeroEntrenamiento() + " registrado correctamente");
        return response;
    }

    // Endpoint 2 - Obtener equipo titular
    public Object obtenerTitulares() {
        MessageResponseDTO response = new MessageResponseDTO();

        // Verificar que se hayan realizado los 3 entrenamientos
        long totalEntrenamientos = entrenamientoRepository.count();
        if (totalEntrenamientos < 3) {
            response.setMessage("No hay suficiente información. Se han realizado "
                    + totalEntrenamientos + " de 3 entrenamientos");
            return response;
        }

        // Obtener todos los jugadores
        List<Jugador> jugadores = jugadorRepository.findAll();

        // Calcular promedio de cada jugador en los 3 entrenamientos
        List<TitularResponseDTO> promedios = new ArrayList<>();

        for (Jugador jugador : jugadores) {
            List<JugadorEntrenamiento> resultados = jugadorEntrenamientoRepository.findByJugador(jugador);

            double sumaResultados = 0;
            for (JugadorEntrenamiento resultado : resultados) {
                sumaResultados += resultado.getResultado();
            }

            double promedio = sumaResultados / resultados.size();

            TitularResponseDTO titular = new TitularResponseDTO();
            titular.setNombre(jugador.getNombre());
            titular.setPromedio(Math.round(promedio * 100.0) / 100.0);
            promedios.add(titular);
        }

        // Ordenar de mayor a menor promedio
        promedios.sort((a, b) -> Double.compare(b.getPromedio(), a.getPromedio()));

        // Retornar los 5 mejores
        List<TitularResponseDTO> titulares = promedios.subList(0, Math.min(5, promedios.size()));
        return titulares;
    }
}