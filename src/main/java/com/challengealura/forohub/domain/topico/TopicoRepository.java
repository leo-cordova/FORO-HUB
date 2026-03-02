package com.challengealura.forohub.domain.topico;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface TopicoRepository extends JpaRepository<Topico, Long> {

    // query merhod para obtener un topico por id y asi aplicar filtros de validacion.
    Optional<Topico> findTopicoById(Long id);

    // Busqueda para validacion de duplicados.
    boolean existsByTituloAndMensaje(String titulo, String mensaje);

    // Búsqueda con filtros: por curso y por año.
    @Query("""
        select t from Topico t
        where (:curso is null or t.curso = :curso)
        and (:anio is null or year(t.fechaCreacion) = :anio)
    """)
    Page<Topico> findByCursoAndAnio(String curso, Integer anio, Pageable paginacion);

    // Verificamos duplicados ignorando el ID del topico actual.
    boolean existsByTituloAndMensajeAndIdNot(String titulo,String mensaje, Long id);
}
