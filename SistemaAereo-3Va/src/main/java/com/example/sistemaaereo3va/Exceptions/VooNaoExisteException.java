package com.example.sistemaaereo3va.Exceptions;

public class VooNaoExisteException extends Exception {
    public VooNaoExisteException() {
        super(" Voo não encontrado.");
    }
}

