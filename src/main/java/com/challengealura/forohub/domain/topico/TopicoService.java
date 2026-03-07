package com.challengealura.forohub.domain.topico;

import com.challengealura.forohub.domain.topico.validaciones.Validador;
import com.challengealura.forohub.domain.topico.validaciones.ValidadorDuplicadosEnActualizacion;
import com.challengealura.forohub.domain.usuario.Usuario;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class TopicoService {

    @Autowired
    private TopicoRepository topicoRepository;

    @Autowired
    private List<Validador> validadores;

    @Autowired
    private ValidadorDuplicadosEnActualizacion validarActualizacion;

    @Transactional
    public DatosDetalleTopico registrar(DatosResgistroTopico datos, Usuario autorLogueado) {
        validadores.forEach(v -> v.validar(datos));

        var topico = new Topico(datos, autorLogueado);
        topicoRepository.save(topico);

        return new DatosDetalleTopico(topico);
    }

    @Transactional
    public Page<DatosDetalleTopico> listar(String curso, Integer anio, Pageable paginacion) {

        return topicoRepository.findByCursoAndAnio(curso, anio, paginacion)
                .map(DatosDetalleTopico::new);
    }

    @Transactional
    public DatosDetalleTopico detallar(Long id) {
        var topico = topicoRepository.findTopicoById(id)
                .orElseThrow(() -> new EntityNotFoundException("Topico no existe"));

        return new DatosDetalleTopico(topico);
    }

    @Transactional
    public DatosDetalleTopico actualizar(DatosActualizacionTopico datos) {
        var topico = topicoRepository.findTopicoById(datos.id())
                        .orElseThrow(() -> new EntityNotFoundException("Topico no encontrado para actualizar"));
        validarActualizacion.validar(datos);

        topico.actualizarDatos(datos);
        return new DatosDetalleTopico(topico);
    }

    @Transactional
    public void desactivar(Long id) {
        var topico = topicoRepository.findTopicoById(id)
                .orElseThrow(() -> new EntityNotFoundException("Topico no encontrado"));
        topico.eliminar();
    }
}
