package com.reto.reactivo.infrastructure.dto;

import lombok.Data;

@Data
public class TecnologiaSimpleResponse {
    private Long id;
    private String nombre;

    public TecnologiaSimpleResponse(Long id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }
}