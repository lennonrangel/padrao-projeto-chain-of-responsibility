package org.example;

public class Ticket {

    private TipoDeTicket tipoDeTicket;

    public Ticket(TipoDeTicket tipoDeTicket) {
        this.tipoDeTicket = tipoDeTicket;
    }

    public TipoDeTicket getNivelTicket() {
        return tipoDeTicket;
    }

    public void setNivelTicket(TipoDeTicket tipoDeTicket) {
        this.tipoDeTicket = tipoDeTicket;
    }
}
