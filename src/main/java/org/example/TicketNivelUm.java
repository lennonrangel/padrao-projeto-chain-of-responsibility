package org.example;

public class TicketNivelUm implements TipoDeTicket {

    private static TicketNivelUm ticketNivelUm;

    private TicketNivelUm() {}

    public static TicketNivelUm getTicketNivelUm() {
        if (ticketNivelUm == null) {
            ticketNivelUm = new TicketNivelUm();
        }
        return ticketNivelUm;
    }
}
