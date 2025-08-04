package com.example.sistemaaereo3va.Negocio.ClassesBasicas;

import java.util.Objects;

public class Passageiro {

    private String nome;
    private String passaporte;
    private String cpf;


    public Passageiro(String nome, String passaporte, String cpf) {
        this.nome = nome;
        this.passaporte = passaporte;
        this.cpf = cpf;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getPassaporte() {
        return passaporte;
    }

    public void setPassaporte(String passaporte) {
        this.passaporte = passaporte;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Passageiro that)) return false;
        return Objects.equals(that.getNome(), that.getNome()) && Objects.equals(getPassaporte(), that.getPassaporte()) && Objects.equals(getCpf(), that.getCpf());
    }

    @Override
    public String toString() {
        return String.format("Nome: %s %s\n CPF: %s\n Passaporte: %s", this.nome, this.cpf, this.passaporte);
    }

}
