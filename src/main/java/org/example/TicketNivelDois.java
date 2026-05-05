package org.example;

public class TicketNivelDois implements TipoDeTicket {

    private static TicketNivelDois ticketNivelDois;

    private TicketNivelDois() {}

    public static TicketNivelDois getTicketNivelDois() {
        if (ticketNivelDois == null) {
            ticketNivelDois = new TicketNivelDois();
        }
        return ticketNivelDois;
    }
}
