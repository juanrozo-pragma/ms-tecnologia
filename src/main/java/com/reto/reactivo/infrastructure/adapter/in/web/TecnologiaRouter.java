package com.reto.reactivo.infrastructure.adapter.in.web;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.ServerResponse;

import static org.springframework.http.MediaType.APPLICATION_JSON;
import static org.springframework.web.reactive.function.server.RequestPredicates.accept;
import static org.springframework.web.reactive.function.server.RequestPredicates.queryParam;
import static org.springframework.web.reactive.function.server.RouterFunctions.route;

@Configuration
public class TecnologiaRouter {

    @Bean
    public RouterFunction<ServerResponse> tecnologiaRoutes(TecnologiaHandler handler) {
        return route()
                .POST("/tecnologias", accept(APPLICATION_JSON), handler::crearTecnologia)
                .GET("/tecnologias/{id}", accept(APPLICATION_JSON), handler::obtenerPorId)
                .GET("/tecnologias", accept(APPLICATION_JSON).and(queryParam("ids", s -> true)), handler::obtenerPorIds)
                .build();
    }
}
