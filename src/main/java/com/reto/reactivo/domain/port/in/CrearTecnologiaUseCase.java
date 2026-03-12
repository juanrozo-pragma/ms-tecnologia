package com.reto.reactivo.domain.port.in;

import com.reto.reactivo.domain.model.Tecnologia;
import reactor.core.publisher.Mono;

public interface CrearTecnologiaUseCase {
    Mono<Tecnologia> ejecutar(String nombre, String descripcion);
}
