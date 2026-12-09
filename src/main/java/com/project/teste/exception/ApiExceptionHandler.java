package com.project.teste.exception;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ApiExceptionHandler {

    @ExceptionHandler(UsuarioDuplicadoException.class)
    public ResponseEntity<ProblemDetail> tratarUsuarioDuplicado(UsuarioDuplicadoException exception) {
        return conflito(exception.getMessage());
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ProblemDetail> tratarViolacaoIntegridade(DataIntegrityViolationException exception) {
        return conflito("O registro viola uma restrição de integridade.");
    }

    private ResponseEntity<ProblemDetail> conflito(String detalhe) {
        ProblemDetail problema = ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, detalhe);
        problema.setTitle("Conflito de cadastro");
        return ResponseEntity.status(HttpStatus.CONFLICT).body(problema);
    }
}
