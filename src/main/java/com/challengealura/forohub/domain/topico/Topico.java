package com.challengealura.forohub.domain.topico;

import com.challengealura.forohub.domain.usuario.Usuario;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.Filter;
import org.hibernate.annotations.FilterDef;
import org.hibernate.annotations.ParamDef;

import java.time.LocalDateTime;

@Getter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
@Entity
@Table(name = "topicos")
@FilterDef(name = "deletedTopicoFilter", parameters = @ParamDef(name = "isDeleted", type = String.class))
@Filter(name = "deletedTopicoFilter", condition = "status != :isDeleted")
public class Topico {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String titulo;
    private String mensaje;
    private LocalDateTime fechaCreacion = LocalDateTime.now();

    @Enumerated(EnumType.STRING)
    private StatusTopico status = StatusTopico.NO_RESPONDIDO;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "autor_id")
    private Usuario autor;
    private String curso;

    public Topico(DatosResgistroTopico datos, Usuario autor) {
        this.titulo = datos.titulo();
        this.mensaje = datos.mensaje();
        this.autor = autor;
        this.curso = datos.curso();
    }

    public void actualizarDatos (DatosActualizacionTopico datos) {
        if(datos.titulo() != null) {
          this.titulo = datos.titulo();
        }
        if(datos.mensaje() != null) {
          this.mensaje = datos.mensaje();
        }
        if(datos.curso() != null) {
          this.curso = datos.curso();
        }
    }

    public void eliminar() {
        this.status = StatusTopico.CERRADO;
    }
}
