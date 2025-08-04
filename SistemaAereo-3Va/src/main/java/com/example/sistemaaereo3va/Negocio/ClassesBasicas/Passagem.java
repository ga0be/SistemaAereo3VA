package com.example.sistemaaereo3va.Negocio.ClassesBasicas;

import java.util.Objects;

public class Passagem  {

    private static int contador = 1;
    private int id;
    private Passageiro passageiro;
    private Voo voo;
    private double precoFinal;

    public Passagem(Passageiro passageiro, Voo voo) {
        this.id = contador++;
        this.passageiro = passageiro;
        this.voo = voo;
        this.precoFinal = voo.calcularPrecoTotal();
    }

    public Passageiro getPassageiro() { return passageiro; }

    public Voo getVoo() { return voo; }

    public double getPrecoFinal() { return precoFinal; }

    public int getId() { return id; }

    public void setId(int id) { this.id = id; }

    public void setPassageiro(Passageiro passageiro) {this.passageiro = passageiro; }

    public void setVoo(Voo voo) {this.voo = voo; }

    public void setPrecoFinal(double precoFinal) {this.precoFinal = precoFinal; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Passagem that)) return false;
        return Objects.equals(that.getPassageiro(), that.getPassageiro()) && Objects.equals(getVoo(), that.getVoo());
    }

    @Override
    public String toString() {
        return String.format("Passageiro: %s\nVoo: %s", this.passageiro, this.voo);
    }
}
