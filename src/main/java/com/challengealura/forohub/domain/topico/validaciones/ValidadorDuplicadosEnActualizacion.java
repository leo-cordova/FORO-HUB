package com.challengealura.forohub.domain.topico.validaciones;

import com.challengealura.forohub.domain.topico.DatosActualizacionTopico;
import com.challengealura.forohub.domain.topico.TopicoRepository;
import jakarta.validation.ValidationException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ValidadorDuplicadosEnActualizacion {

    @Autowired
    private TopicoRepository respository;

    public void validar(DatosActualizacionTopico datos) {

        var topicoDuplicado = respository.existsByTituloAndMensajeAndIdNot(datos.titulo(),datos.mensaje(), datos.id());

        if (topicoDuplicado) {
            throw new ValidationException("Ya existe otro tópico con el mismo título y mensaje");
        }

    }
}
