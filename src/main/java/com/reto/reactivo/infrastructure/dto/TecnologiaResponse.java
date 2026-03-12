package com.reto.reactivo.infrastructure.dto;

import lombok.Data;

@Data
public class TecnologiaResponse {
    private Long id;
    private String nombre;
    private String descripcion;

    public TecnologiaResponse(Long id, String nombre, String descripcion) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
    }
}
