package org.example;

public class TicketNivelTres implements TipoDeTicket {

    private static TicketNivelTres ticketNivelTres;

    private TicketNivelTres() {}

    public static TicketNivelTres getTicketNivelTres() {
        if (ticketNivelTres == null) {
            ticketNivelTres = new TicketNivelTres();
        }
        return ticketNivelTres;
    }
}
