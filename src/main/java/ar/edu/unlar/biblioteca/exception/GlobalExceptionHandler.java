package ar.edu.unlar.biblioteca.exception;

import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.http.ResponseEntity;

import ar.edu.unlar.biblioteca.dto.ErrorResponse;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MaterialNoEncontradoException.class)
    public ResponseEntity<ErrorResponse> manejarNoEncontrado(MaterialNoEncontradoException e) {

        ErrorResponse error = new ErrorResponse(e.getMessage());

        return ResponseEntity.status(404).body(error);
    }

    @ExceptionHandler(MaterialNoDisponibleException.class)
    public ResponseEntity<ErrorResponse> manejarNoDisponible(
        MaterialNoDisponibleException e) {

        ErrorResponse error = new ErrorResponse(e.getMessage());

        return ResponseEntity.status(409).body(error);
    }

    @ExceptionHandler(MaterialNoPrestadoException.class)
    public ResponseEntity<ErrorResponse> manejarNoDisponible(
        MaterialNoPrestadoException e) {

        ErrorResponse error = new ErrorResponse(e.getMessage());

        return ResponseEntity.status(409).body(error);
    }
}
