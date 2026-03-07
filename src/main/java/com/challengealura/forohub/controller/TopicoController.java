package com.challengealura.forohub.controller;

import com.challengealura.forohub.domain.topico.DatosActualizacionTopico;
import com.challengealura.forohub.domain.topico.DatosDetalleTopico;
import com.challengealura.forohub.domain.topico.DatosDetalleTopicoModelAssembler;
import com.challengealura.forohub.domain.topico.DatosResgistroTopico;
import com.challengealura.forohub.domain.usuario.Usuario;
import com.challengealura.forohub.domain.topico.TopicoService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.data.web.PagedResourcesAssembler;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.PagedModel;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

@RestController
@RequestMapping("/topicos")
public class TopicoController {

    @Autowired
    private TopicoService service;

    @Autowired
    private PagedResourcesAssembler<DatosDetalleTopico> resourcesAssembler;

    @Autowired
    private DatosDetalleTopicoModelAssembler assembler;

    @PostMapping
    @Transactional
    public ResponseEntity<DatosDetalleTopico> registrar(
            @RequestBody @Valid DatosResgistroTopico datos,
            @AuthenticationPrincipal Usuario autorLogueado,
            UriComponentsBuilder uriBuilder) {

        var detalleTopico = service.registrar(datos, autorLogueado);
        var uri = uriBuilder.path("/topicos/{id}")
                .buildAndExpand(detalleTopico.id())
                .toUri();
        return ResponseEntity.created(uri).body(detalleTopico);
    }

    @GetMapping
    public ResponseEntity<PagedModel<EntityModel<DatosDetalleTopico>>> listar(
            @RequestParam(required = false) String curso,
            @RequestParam(required = false) Integer anio,
            @PageableDefault(size = 10, sort = {"fechaCreacion"}, direction = Sort.Direction.DESC) Pageable paginacion) {

        Page<DatosDetalleTopico> pagina = service.listar(curso, anio, paginacion);

        return ResponseEntity.ok((resourcesAssembler.toModel(pagina, assembler)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<DatosDetalleTopico> detallar(
            @PathVariable @Positive(message = "El id debe ser un número positivo") Long id) {

        var detalleTopico = service.detallar(id);
        return ResponseEntity.ok(detalleTopico);
    }

    @PutMapping
    public ResponseEntity<DatosDetalleTopico> actualizar(@RequestBody @Valid DatosActualizacionTopico datos) {
        var topicoActualizado = service.actualizar(datos);

        return ResponseEntity.ok(topicoActualizado);
    }

    @DeleteMapping("{id}")
    public ResponseEntity eliminar(@PathVariable Long id) {
        service.desactivar(id);

        return ResponseEntity.noContent().build();
    }
}
