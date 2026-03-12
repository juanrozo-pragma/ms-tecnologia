package com.reto.reactivo.domain.service;

import com.reto.reactivo.domain.exception.TecnologiaException;
import com.reto.reactivo.domain.model.Tecnologia;
import com.reto.reactivo.domain.port.out.TecnologiaPersistencePort;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CrearTecnologiaServiceTest {

    @Mock
    private TecnologiaPersistencePort repository;

    @InjectMocks
    private CrearTecnologiaService service;

    @BeforeEach
    void setUp() {
        // Reset mocks si es necesario
    }

    @Test
    void crearTecnologia_exito() {
        // Arrange
        String nombre = "Java 17";
        String descripcion = "Lenguaje de programación orientado a objetos";
        Tecnologia tecnologiaGuardada = new Tecnologia(1L, nombre, descripcion);

        when(repository.existsByNombre(nombre)).thenReturn(Mono.just(false));
        when(repository.save(any(Tecnologia.class))).thenReturn(Mono.just(tecnologiaGuardada));

        // Act & Assert
        StepVerifier.create(service.ejecutar(nombre, descripcion))
                .expectNextMatches(t ->
                        t.getId().equals(1L) &&
                                t.getNombre().equals(nombre) &&
                                t.getDescripcion().equals(descripcion)
                )
                .verifyComplete();

        verify(repository).existsByNombre(nombre);
        verify(repository).save(argThat(t ->
                t.getNombre().equals(nombre) && t.getDescripcion().equals(descripcion)
        ));
    }

    @Test
    void crearTecnologia_nombreDuplicado_lanzaExcepcion() {
        // Arrange
        String nombre = "Java";
        when(repository.existsByNombre(nombre)).thenReturn(Mono.just(true));

        // Act & Assert
        StepVerifier.create(service.ejecutar(nombre, "Descripción válida"))
                .expectErrorMatches(throwable ->
                        throwable instanceof TecnologiaException &&
                                throwable.getMessage().contains("Ya existe una tecnología con el nombre")
                )
                .verify();

        verify(repository).existsByNombre(nombre);
        verifyNoMoreInteractions(repository);
    }

    @Test
    void crearTecnologia_nombreInvalido_lanzaExcepcionEnConstructor() {
        String nombreInvalido = "";

        when(repository.existsByNombre(nombreInvalido)).thenReturn(Mono.just(false));

        StepVerifier.create(service.ejecutar(nombreInvalido, "Descripción válida"))
                .expectErrorMatches(throwable ->
                        throwable instanceof IllegalArgumentException &&
                                throwable.getMessage().contains("El nombre es obligatorio")
                )
                .verify();

        verify(repository).existsByNombre(nombreInvalido);
        verifyNoMoreInteractions(repository);
    }
}