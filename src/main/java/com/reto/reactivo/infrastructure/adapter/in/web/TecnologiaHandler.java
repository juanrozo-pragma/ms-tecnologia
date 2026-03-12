package com.reto.reactivo.infrastructure.adapter.in.web;

import com.reto.reactivo.domain.port.in.CrearTecnologiaUseCase;
import com.reto.reactivo.domain.port.in.ObtenerTecnologiaUseCase;
import com.reto.reactivo.infrastructure.dto.TecnologiaRequest;
import com.reto.reactivo.infrastructure.dto.TecnologiaResponse;
import com.reto.reactivo.infrastructure.dto.TecnologiaSimpleResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

import java.net.URI;
import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class TecnologiaHandler {

    private final CrearTecnologiaUseCase crearTecnologiaUseCase;
    private final ObtenerTecnologiaUseCase obtenerTecnologiaUseCase;

    public Mono<ServerResponse> crearTecnologia(ServerRequest request) {
        return request.bodyToMono(TecnologiaRequest.class)
                .flatMap(req -> crearTecnologiaUseCase.ejecutar(
                        req.getNombre(),
                        req.getDescripcion()
                ))
                .flatMap(tecnologia -> ServerResponse
                        .created(URI.create("/tecnologias/" + tecnologia.getId()))
                        .contentType(MediaType.APPLICATION_JSON)
                        .bodyValue(new TecnologiaResponse(
                                tecnologia.getId(),
                                tecnologia.getNombre(),
                                tecnologia.getDescripcion()
                        )))
                .onErrorResume(IllegalArgumentException.class, e ->
                        ServerResponse.badRequest().bodyValue(e.getMessage()))
                .onErrorResume(Exception.class, e ->
                        ServerResponse.status(500).bodyValue("Error interno: " + e.getMessage()));
    }

    public Mono<ServerResponse> obtenerPorId(ServerRequest request) {
        Long id = Long.valueOf(request.pathVariable("id"));
        return obtenerTecnologiaUseCase.porId(id)
                .map(t -> new TecnologiaSimpleResponse(t.getId(), t.getNombre()))
                .flatMap(response -> ServerResponse.ok()
                        .contentType(MediaType.APPLICATION_JSON)
                        .bodyValue(response))
                .switchIfEmpty(ServerResponse.notFound().build())
                .onErrorResume(Exception.class, e ->
                        ServerResponse.status(500).bodyValue("Error al obtener tecnología: " + e.getMessage()));
    }

    public Mono<ServerResponse> obtenerPorIds(ServerRequest request) {
        String idsParam = request.queryParam("ids").orElse("");
        if (idsParam.isBlank()) {
            return ServerResponse.badRequest().bodyValue("Parámetro 'ids' requerido (ej: 1,2,3)");
        }

        Set<Long> ids;
        try {
            ids = Arrays.stream(idsParam.split(","))
                    .map(String::trim)
                    .map(Long::parseLong)
                    .collect(Collectors.toSet());
        } catch (NumberFormatException e) {
            return ServerResponse.badRequest().bodyValue("IDs inválidos: deben ser números separados por coma");
        }

        return obtenerTecnologiaUseCase.porIds(ids)
                .map(t -> new TecnologiaSimpleResponse(t.getId(), t.getNombre()))
                .collectList()
                .flatMap(responses -> ServerResponse.ok()
                        .contentType(MediaType.APPLICATION_JSON)
                        .bodyValue(responses))
                .onErrorResume(Exception.class, e ->
                        ServerResponse.status(500).bodyValue("Error al obtener tecnologías: " + e.getMessage()));
    }
}
