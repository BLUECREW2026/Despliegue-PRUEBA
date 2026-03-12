package com.bluecrew.api.repository;

import com.bluecrew.api.model.Calificacion;
import com.bluecrew.api.model.CalificacionId;
import com.bluecrew.api.model.Evento;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface CalificacionRepository extends JpaRepository<Calificacion, CalificacionId> {

    // Consulta con SQL mapeado
    @Query(value = "SELECT * FROM calificaciones", nativeQuery = true)
    List<Calificacion> findSqlAll();

    // Consulta con SQL mapeado corregida para clave compuesta
    @Query(value = "SELECT * FROM calificaciones WHERE id_usuario = :#{#id.usuarioId} AND id_evento = :#{#id.eventoId}", nativeQuery = true)
    Calificacion findSqlById(@Param("id") CalificacionId calId);

    // Consulta con SQL mapeado (quitamos el alias 'as calificaciones' para evitar
    // errores de casteo)
    @Query(value = "SELECT COUNT(*) FROM calificaciones", nativeQuery = true)
    Long countSql();

    @Query(value = "SELECT * FROM calificaciones WHERE id_evento = :eventoId", nativeQuery = true)
    List<Calificacion> findSqlByEventoId(@Param("eventoId") Long eventoId);
}