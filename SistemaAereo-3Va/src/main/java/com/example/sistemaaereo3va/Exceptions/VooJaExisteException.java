package com.example.sistemaaereo3va.Exceptions;

public class VooJaExisteException extends RuntimeException {
    public VooJaExisteException() {
        super(" Voo Já cadastrado.");
    }
}
