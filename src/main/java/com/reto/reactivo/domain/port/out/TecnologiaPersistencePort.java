package com.reto.reactivo.domain.port.out;

import com.reto.reactivo.domain.model.Tecnologia;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.Set;

public interface TecnologiaPersistencePort {
    Mono<Tecnologia> save(Tecnologia tecnologia);
    Mono<Boolean> existsByNombre(String nombre);
    Mono<Tecnologia> findById(Long id);
    Flux<Tecnologia> findByIds(Set<Long> ids);
}
