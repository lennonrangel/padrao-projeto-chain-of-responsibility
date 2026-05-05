package org.example;

public class SuporteGerente extends Suporte {

    public SuporteGerente(Suporte maiorNivel) {
        listaTicket.add(TicketNivelQuatro.getTicketNivelQuatro());
        setSuporteMaiorNivel(maiorNivel);
    }

    @Override
    public String getNivelSuporte() {
        return "Gerente";
    }
}
