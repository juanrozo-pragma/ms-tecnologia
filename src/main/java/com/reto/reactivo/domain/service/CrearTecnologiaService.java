package com.reto.reactivo.domain.service;

import com.reto.reactivo.domain.exception.TecnologiaException;
import com.reto.reactivo.domain.model.Tecnologia;
import com.reto.reactivo.domain.port.in.CrearTecnologiaUseCase;
import com.reto.reactivo.domain.port.out.TecnologiaPersistencePort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class CrearTecnologiaService implements CrearTecnologiaUseCase {
    private final TecnologiaPersistencePort repository;

    @Override
    public Mono<Tecnologia> ejecutar(String nombre, String descripcion) {
        return repository.existsByNombre(nombre)
                .flatMap(exists -> {
                    if (Boolean.TRUE.equals(exists)) {
                        return Mono.error(new TecnologiaException("Ya existe una tecnología con el nombre: " + nombre));
                    }
                    return Mono.just(new Tecnologia(null, nombre, descripcion));
                })
                .flatMap(repository::save);
    }
}
