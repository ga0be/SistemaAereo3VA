package com.example.sistemaaereo3va.Interface;

import com.example.sistemaaereo3va.Exceptions.PassageiroJaExisteException;
import com.example.sistemaaereo3va.Exceptions.PassageiroNaoExisteException;
import com.example.sistemaaereo3va.Exceptions.VooJaExisteException;
import com.example.sistemaaereo3va.Exceptions.VooNaoExisteException;
import com.example.sistemaaereo3va.Negocio.ClassesBasicas.Passageiro;
import com.example.sistemaaereo3va.Negocio.ClassesBasicas.Passagem;
import com.example.sistemaaereo3va.Negocio.ClassesBasicas.Voo;

import java.util.List;

public interface SIstemaAereoInterface {


    public void cadastrarVoo(Voo voo) throws VooJaExisteException;
    public void cadastrarPassageiro(Passageiro passageiro) throws PassageiroJaExisteException;
    public Passagem comprarPassagem(String cpf, String numeroVoo) throws VooNaoExisteException, PassageiroNaoExisteException;
   public List<Passagem> listarReservas(String cpf) throws  PassageiroNaoExisteException;
}
