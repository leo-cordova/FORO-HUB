package com.challengealura.forohub.domain.topico;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.hibernate.Session;
import org.springframework.stereotype.Component;

@Aspect // indica que es un aspecto que se encargará de aplicar lógica transversal a ciertos puntos de la aplicación
@Component
public class TopicoFilterAspect {

    @PersistenceContext
    private EntityManager entityManager;

    // aplica el filtro antes de ejecutar los metodos listar, detallar y actualizar del servicio de topicos
    @Before("execution(* com.challengealura.forohub.domain.topico.TopicoService.listar(..)) || " +
            "execution(* com.challengealura.forohub.domain.topico.TopicoService.detallar(..)) || " +
            "execution(* com.challengealura.forohub.domain.topico.TopicoService.actualizar(..)) || " +
            "execution(* com.challengealura.forohub.domain.topico.TopicoService.desactivar(..))")
    public void aplicarFiltroTopico() {
        Session session = entityManager.unwrap(Session.class);
        session.enableFilter("deletedTopicoFilter")
                .setParameter("isDeleted", StatusTopico.CERRADO.name());
    }
}

