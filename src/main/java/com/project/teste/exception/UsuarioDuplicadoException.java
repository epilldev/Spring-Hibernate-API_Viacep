package com.project.teste.exception;

public class UsuarioDuplicadoException extends RuntimeException {

    public UsuarioDuplicadoException() {
        super("Já existe usuário cadastrado com este CPF ou e-mail.");
    }
}
