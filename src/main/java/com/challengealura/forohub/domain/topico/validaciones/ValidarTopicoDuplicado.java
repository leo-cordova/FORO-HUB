package com.challengealura.forohub.domain.topico.validaciones;

import com.challengealura.forohub.domain.topico.DatosResgistroTopico;
import com.challengealura.forohub.domain.topico.TopicoRepository;
import jakarta.validation.ValidationException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ValidarTopicoDuplicado implements Validador{

    @Autowired
    private TopicoRepository respository;

    @Override
    public void validar(DatosResgistroTopico datos) {
        var existeTopico = respository.existsByTituloAndMensaje(datos.titulo(), datos.mensaje());
        if(existeTopico) {
            throw new ValidationException("Ya existe un topico con el mismo titulo y mensaje");
        }
    }
}
