package com.reto.reactivo.infrastructure.adapter.out.r2dbc;

import com.reto.reactivo.domain.model.Tecnologia;
import com.reto.reactivo.domain.port.out.TecnologiaPersistencePort;
import io.r2dbc.spi.Row;
import org.springframework.r2dbc.core.DatabaseClient;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.Set;
import java.util.stream.Collectors;

@Repository
public class TecnologiaR2dbcRepository implements TecnologiaPersistencePort {

    private final DatabaseClient databaseClient;

    public TecnologiaR2dbcRepository(DatabaseClient databaseClient) {
        this.databaseClient = databaseClient;
    }

    @Override
    public Mono<Tecnologia> save(Tecnologia tecnologia) {
        return databaseClient.sql("""
            INSERT INTO tecnologias (nombre, descripcion)
            VALUES (:nombre, :descripcion)
            """)
                .bind("nombre", tecnologia.getNombre())
                .bind("descripcion", tecnologia.getDescripcion())
                .fetch()
                .rowsUpdated()
                .then(
                        databaseClient.sql("SELECT LAST_INSERT_ID() AS id")
                                .map(row -> row.get("id", Long.class))
                                .one()            // Mono<Long>
                )
                .map(newId -> tecnologia.withId(newId));
    }

    @Override
    public Mono<Boolean> existsByNombre(String nombre) {
        return databaseClient.sql("""
            SELECT EXISTS (
                SELECT 1 FROM tecnologias WHERE nombre = :nombre
            ) AS existe
            """)
                .bind("nombre", nombre)
                .map(row -> {
                    Integer existe = row.get("existe", Integer.class);
                    return existe != null && existe == 1;
                })
                .one()
                .defaultIfEmpty(false);
    }

    @Override
    public Mono<Tecnologia> findById(Long id) {
        return databaseClient.sql("""
            SELECT id, nombre, descripcion
            FROM tecnologias
            WHERE id = :id
            """)
                .bind("id", id)
                .map((row, metadata) -> mapRowToTecnologia(row))
                .one();
    }

    @Override
    public Flux<Tecnologia> findByIds(Set<Long> ids) {
        if (ids == null || ids.isEmpty()) {
            return Flux.empty();
        }

        String placeholders = ids.stream()
                .map(id -> "?")
                .collect(Collectors.joining(","));

        String sql = "SELECT id, nombre, descripcion\nFROM tecnologias\nWHERE id IN (" + placeholders + ")";

        DatabaseClient.GenericExecuteSpec spec = databaseClient.sql(sql);
        int index = 0;
        for (Long id : ids) {
            spec = spec.bind(index, id);
            index++;
        }

        return spec.map((row, metadata) -> mapRowToTecnologia(row)).all();
    }

    private Tecnologia mapRowToTecnologia(Row row) {
        return Tecnologia.builder()
                .id(row.get("id", Long.class))
                .nombre(row.get("nombre", String.class))
                .descripcion(row.get("descripcion", String.class))
                .build();
    }
}
