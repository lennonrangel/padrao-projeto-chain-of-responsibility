package org.example;

public class SuporteAtendente extends Suporte {

    public SuporteAtendente(Suporte maiorNivel) {
        listaTicket.add(TicketNivelUm.getTicketNivelUm());
        setSuporteMaiorNivel(maiorNivel);
    }

    @Override
    public String getNivelSuporte() {
        return "Atendente";
    }
}
