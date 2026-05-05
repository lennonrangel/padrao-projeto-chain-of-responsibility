package org.example;

public class TicketNivelQuatro implements TipoDeTicket {

    private static TicketNivelQuatro ticketNivelQuatro;

    private TicketNivelQuatro() {}

    public static TicketNivelQuatro getTicketNivelQuatro() {
        if (ticketNivelQuatro == null) {
            ticketNivelQuatro = new TicketNivelQuatro();
        }
        return ticketNivelQuatro;
    }
}
