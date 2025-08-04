package com.example.sistemaaereo3va.Exceptions;

public class PassageiroJaExisteException extends Exception{
    public PassageiroJaExisteException(){
        super("Passageiro já cadastrado");
    }
}
