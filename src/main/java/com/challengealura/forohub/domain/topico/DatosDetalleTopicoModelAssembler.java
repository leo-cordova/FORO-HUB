package com.challengealura.forohub.domain.topico;

import jakarta.validation.constraints.NotNull;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.RepresentationModelAssembler;
import org.springframework.stereotype.Component;

@Component
public class DatosDetalleTopicoModelAssembler implements RepresentationModelAssembler<DatosDetalleTopico, EntityModel<DatosDetalleTopico>> {

    @Override
    @NotNull
    public EntityModel<DatosDetalleTopico> toModel(DatosDetalleTopico datosDetalleTopico) {
        return EntityModel.of(datosDetalleTopico);
    }
}
