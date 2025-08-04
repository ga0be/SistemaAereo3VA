package com.example.sistemaaereo3va.Negocio.ClassesBasicas;

import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;


public abstract class Voo {

    private String numeroVoo;
    private String origem;
    private String destino;
    private ZonedDateTime horaChegada;
    private ZonedDateTime horaSaida;
    private double precoBasico;

    public Voo(String numeroVoo, String origem, String destino, ZonedDateTime horaChegada, ZonedDateTime horaSaida, double precoBasico) {
        this.numeroVoo = numeroVoo;
        this.origem = origem;
        this.destino = destino;
        this.horaChegada = horaChegada;
        this.horaSaida = horaSaida;
        this.precoBasico = precoBasico;

    }

    public String getNumeroVoo() {
        return numeroVoo;
    }

    public void setNumeroVoo(String numeroVoo) {
        this.numeroVoo = numeroVoo;
    }

    public String getOrigem() {
        return origem;
    }

    public void setOrigem(String origem) {
        this.origem = origem;
    }

    public String getDestino() {
        return destino;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public ZonedDateTime getHoraChegada() {
        return horaChegada;
    }

    public void setHoraChegada(ZonedDateTime horaChegada) {
        this.horaChegada = horaChegada;
    }

    public ZonedDateTime getHoraSaida() {
        return horaSaida;
    }

    public void setHoraSaida(ZonedDateTime horaSaida) {
        this.horaSaida = horaSaida;
    }

    public double getPrecoBasico() {
        return precoBasico;
    }

    public void setPrecoBasico(double precoBasico) {
        this.precoBasico = precoBasico;
    }

    public abstract double calcularPrecoTotal();


    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm z");
        return String.format("Origem: %s --> Destino: %s\n  Horario de saida: %s\n  Horario de chegada: %s",
                this.origem, this.destino, formatter.format(this.horaSaida), formatter.format(this.horaChegada));
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Voo that)) return false;
        return Objects.equals(that.getNumeroVoo(), that.getNumeroVoo()) && Objects.equals(getHoraChegada(), that.getHoraChegada()) && Objects.equals(getHoraSaida(), that.getHoraSaida()) && Objects.equals(getOrigem(), that.getOrigem()) && Objects.equals(getDestino(), that.getDestino()) && Objects.equals(getPrecoBasico(), that.getPrecoBasico());
    }

    public boolean compareTo(Voo voo) {
        if (this.numeroVoo== voo.numeroVoo){
            return true;
        }
        return false;
    }

}



