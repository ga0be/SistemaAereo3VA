package com.example.sistemaaereo3va.Negocio.ClassesBasicas;

import java.time.ZonedDateTime;

public class VooInternacional extends Voo {


    public VooInternacional(String numeroVoo, String origem, String destino, ZonedDateTime horaChegada, ZonedDateTime horaSaida, double precoBasico, double custoAdicional) {

        super(numeroVoo, origem, destino, horaChegada, horaSaida, precoBasico);
    }

//30% do valor do preço é a taxa para voos internacionais

    @Override
    public double calcularPrecoTotal() {
        return getPrecoBasico() * 0.3 + getPrecoBasico();
    }

}