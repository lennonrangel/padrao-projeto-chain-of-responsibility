package org.example;

public class SuporteEspecialista extends Suporte {

    public SuporteEspecialista(Suporte maiorNivel) {
        listaTicket.add(TicketNivelTres.getTicketNivelTres());
        setSuporteMaiorNivel(maiorNivel);
    }

    @Override
    public String getNivelSuporte() {
        return "Especialista";
    }
}
