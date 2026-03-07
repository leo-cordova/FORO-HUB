package com.challengealura.forohub.infra.errores;

import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.ValidationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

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

    // maneja el error del JSON mal formado o no legible.
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<Object> tratarError400(HttpMessageNotReadableException e){
        var body = MensajeError.of(HttpStatus.BAD_REQUEST, "El cuerpo de la solicitud no es legible o está mal formado");
        return ResponseEntity.badRequest().body(body);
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

    // maneja el error de formato invalido en la solicitud.
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<Object> tratarErrorFormato(MethodArgumentTypeMismatchException e) {
        var error = MensajeError.of(HttpStatus.BAD_REQUEST, "El formato de la solicitud es inválido: " + e.getMessage());
        return ResponseEntity.badRequest().body(error);
    }

    // manejador generico
//    @ExceptionHandler(Exception.class)
//    public ResponseEntity<Object> tratadorGenerico(Exception e) {
//        e.printStackTrace();
//
//        var error = MensajeError.of(HttpStatus.INTERNAL_SERVER_ERROR,
//                "Ha ocurrido un error inesperado. Por favor, intente nuevamente más tarde.");
//        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
//    }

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
