package com.reto.reactivo.domain.port.in;

import com.reto.reactivo.domain.model.Tecnologia;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.Set;

public interface ObtenerTecnologiaUseCase {
    Mono<Tecnologia> porId(Long id);

    Flux<Tecnologia> porIds(Set<Long> ids);
}
