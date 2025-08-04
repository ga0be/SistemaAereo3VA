package com.example.sistemaaereo3va.Dados;

import com.example.sistemaaereo3va.Exceptions.PassageiroJaExisteException;
import com.example.sistemaaereo3va.Exceptions.PassageiroNaoExisteException;
import com.example.sistemaaereo3va.Exceptions.VooJaExisteException;
import com.example.sistemaaereo3va.Exceptions.VooNaoExisteException;
import com.example.sistemaaereo3va.Interface.SIstemaAereoInterface;
import com.example.sistemaaereo3va.Negocio.ClassesBasicas.Passageiro;
import com.example.sistemaaereo3va.Negocio.ClassesBasicas.Passagem;
import com.example.sistemaaereo3va.Negocio.ClassesBasicas.Voo;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SistemaAereoGerenciamento implements SIstemaAereoInterface {

    private List<Voo> voos = new ArrayList<>();
    private Map<String, Passageiro> passageiros = new HashMap<>();
    private List<Passagem> passagens = new ArrayList<>();


    @Override
    public void cadastrarVoo(Voo voo) throws VooJaExisteException {
        if (!this.voos.contains(voo)) {
            this.voos.add(voo);
        } else {
            throw new VooJaExisteException();
        }
    }

    @Override
    public void cadastrarPassageiro(Passageiro passageiro) throws PassageiroJaExisteException {
        if (passageiros.containsKey(passageiro.getCpf())) {
            throw new PassageiroJaExisteException();
        }
        passageiros.put(passageiro.getCpf(), passageiro);
    }

    @Override
    public List<Passagem> listarReservas(String cpf) throws PassageiroNaoExisteException {
        if (!passageiros.containsKey(cpf)) {
            throw new PassageiroNaoExisteException();
        }

        return passagens.stream()
                .filter(p -> p.getPassageiro().getCpf().equals(cpf))
                .toList();
    }

    @Override
    public Passagem comprarPassagem(String cpf, String numeroVoo) throws VooNaoExisteException, PassageiroNaoExisteException {
        Passageiro passageiro = passageiros.get(cpf);
        if (passageiro == null) {
            throw new PassageiroNaoExisteException();
        }

        Voo voo = voos.stream()
                .filter(v -> v.getNumeroVoo().equals(numeroVoo))
                .findFirst()
                .orElseThrow(() -> new VooNaoExisteException());

        Passagem passagem = new Passagem(passageiro, voo);
        passagens.add(passagem);

        return passagem;
    }






}
