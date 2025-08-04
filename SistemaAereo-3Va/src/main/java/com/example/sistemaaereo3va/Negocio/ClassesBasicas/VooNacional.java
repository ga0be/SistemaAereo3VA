package com.example.sistemaaereo3va.Negocio.ClassesBasicas;

import java.time.ZonedDateTime;

public class VooNacional extends Voo {

    private double promocaoVooNacional;


    public VooNacional(String numeroVoo, String origem, String destino, ZonedDateTime horaChegada, ZonedDateTime horaSaida, double precoBasico, double promocaoVooNacional) {

        super(numeroVoo, origem, destino, horaChegada, horaSaida, precoBasico);
        this.promocaoVooNacional =  promocaoVooNacional;
    }

    @Override
    public double calcularPrecoTotal() {
        return getPrecoBasico() - promocaoVooNacional;
    }

}

