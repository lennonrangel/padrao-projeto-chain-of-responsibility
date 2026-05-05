package org.example;

import java.util.ArrayList;

public abstract class Suporte {

    protected ArrayList<TipoDeTicket> listaTicket = new ArrayList();
    private Suporte suporteMaiorNivel;

    public Suporte getSuporteMaiorNivel() {
        return suporteMaiorNivel;
    }

    public void setSuporteMaiorNivel(Suporte suporteMaiorNivel) {
        this.suporteMaiorNivel = suporteMaiorNivel;
    }

    public abstract String getNivelSuporte();

    public String resolverTicket(Ticket ticket) {
        if (listaTicket.contains(ticket.getNivelTicket())) {
            return getNivelSuporte();
        } else {
            if (suporteMaiorNivel != null) {
                return suporteMaiorNivel.resolverTicket(ticket);
            } else {
                return "Ticket aberto incorretamente";
            }
        }
    }
}
