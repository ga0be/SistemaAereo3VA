package com.example.sistemaaereo3va.Exceptions;

public class PassageiroNaoExisteException extends Exception {
    public PassageiroNaoExisteException() {
        super("Passageiro não encontrado.");
    }
}

