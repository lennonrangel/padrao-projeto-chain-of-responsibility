package org.example;

public class SuporteTecnico extends Suporte {

    public SuporteTecnico(Suporte maiorNivel) {
        listaTicket.add(TicketNivelDois.getTicketNivelDois());
        setSuporteMaiorNivel(maiorNivel);
    }

    @Override
    public String getNivelSuporte() {
        return "Tecnico";
    }
}
