package com.reto.reactivo.domain.service;

import com.reto.reactivo.domain.model.Tecnologia;
import com.reto.reactivo.domain.port.in.ObtenerTecnologiaUseCase;
import com.reto.reactivo.domain.port.out.TecnologiaPersistencePort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class ObtenerTecnologiaService implements ObtenerTecnologiaUseCase {
    private final TecnologiaPersistencePort repository;

    @Override
    public Mono<Tecnologia> porId(Long id) {
        return repository.findById(id);
    }

    @Override
    public Flux<Tecnologia> porIds(Set<Long> ids) {
        if (ids == null || ids.isEmpty()) {
            return Flux.empty();
        }
        return repository.findByIds(ids);
    }
}
