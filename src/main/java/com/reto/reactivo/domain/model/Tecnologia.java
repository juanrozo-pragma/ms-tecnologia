package com.reto.reactivo.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Getter
@Setter
@Builder
@NoArgsConstructor
public class Tecnologia {
    private Long id;
    private String nombre;
    private String descripcion;

    public Tecnologia(Long id, String nombre, String descripcion) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre es obligatorio");
        }
        if (nombre.length() > 50) {
            throw new IllegalArgumentException("El nombre no puede exceder 50 caracteres");
        }
        if (descripcion == null || descripcion.trim().isEmpty()) {
            throw new IllegalArgumentException("La descripción es obligatoria");
        }
        if (descripcion.length() > 90) {
            throw new IllegalArgumentException("La descripción no puede exceder 90 caracteres");
        }

        this.id = id;
        this.nombre = nombre.trim();
        this.descripcion = descripcion.trim();
    }

    // Método para crear una nueva instancia con ID (usado después de persistir)
    public Tecnologia withId(Long newId) {
        return new Tecnologia(newId, this.nombre, this.descripcion);
    }
}
