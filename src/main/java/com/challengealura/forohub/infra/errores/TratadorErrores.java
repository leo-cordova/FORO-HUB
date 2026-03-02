package com.challengealura.forohub.infra.errores;

import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.ValidationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

@RestControllerAdvice
public class TratadorErrores {

    // maneja el error cuando no se encuentra un registro.
    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<Object> tratarError404(EntityNotFoundException e){
        var body = MensajeError.of (HttpStatus.NOT_FOUND, e.getMessage() != null ? e.getMessage() : "Recurso no encontrado");
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(body);
    }

    // maneja el error de validacion.
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Object> tratarError400(MethodArgumentNotValidException e) {
        var errores = e.getFieldErrors().stream()
                .map(DatosErrorValidacion::new)
                .collect(Collectors.toList());
        return ResponseEntity.badRequest().body(errores);
    }

    // maneja el error de reglas de negocio.
    @ExceptionHandler(ValidationException.class)
    public ResponseEntity<Object> tratarErrorDeValidacion(ValidationException e) {
        var error = MensajeError.of(HttpStatus.BAD_REQUEST, e.getMessage());
        return ResponseEntity.badRequest().body(error);
    }

    private record MensajeError(int status, String error) {
        static MensajeError of(HttpStatus status, String mensaje) {
            return new MensajeError(status.value(), mensaje);
        }
    }

    // Record.
    private record DatosErrorValidacion(String campo, String error) {
        public DatosErrorValidacion(FieldError error) {
            this(error.getField(), error.getDefaultMessage());
        }
    }

}
