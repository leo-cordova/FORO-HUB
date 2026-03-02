package com.challengealura.forohub.domain.topico;

import jakarta.validation.constraints.NotBlank;

public record DatosResgistroTopico(
        @NotBlank String titulo,
        @NotBlank String mensaje,
        @NotBlank String autor,
        @NotBlank String curso
) {
}
