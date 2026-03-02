package com.challengealura.forohub.service;

import com.challengealura.forohub.domain.topico.*;
import com.challengealura.forohub.domain.topico.validaciones.Validador;
import com.challengealura.forohub.domain.topico.validaciones.ValidadorDuplicadosEnActualizacion;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityNotFoundException;
import org.hibernate.Session;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class TopicoService {

    @Autowired
    private TopicoRepository repository;

    @Autowired
    private List<Validador> validadores;

    @Autowired
    private ValidadorDuplicadosEnActualizacion validarActualizacion;

    @Transactional
    public DatosDetalleTopico registrar(DatosResgistroTopico datos) {
        validadores.forEach(v -> v.validar(datos));

        var topico = new Topico(datos);
        repository.save(topico);

        return new DatosDetalleTopico(topico);
    }

    @Transactional
    public Page<DatosDetalleTopico> listar(String curso, Integer anio, Pageable paginacion) {

        return repository.findByCursoAndAnio(curso, anio, paginacion)
                .map(DatosDetalleTopico::new);
    }

    @Transactional
    public DatosDetalleTopico detallar(Long id) {
        var topico = repository.findTopicoById(id)
                .orElseThrow(() -> new EntityNotFoundException("Topico no existe"));

        return new DatosDetalleTopico(topico);
    }

    @Transactional
    public DatosDetalleTopico actualizar(DatosActualizacionTopico datos) {
        var topico = repository.findTopicoById(datos.id())
                        .orElseThrow(() -> new EntityNotFoundException("Topico no encontrado para actualizar"));
        validarActualizacion.validar(datos);

        topico.actualizarDatos(datos);
        return new DatosDetalleTopico(topico);
    }

    @Transactional
    public void desactivar(Long id) {
        var topico = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Topico no encontrado"));
        topico.eliminar();
    }
}
