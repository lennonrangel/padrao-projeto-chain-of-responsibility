package org.example;

public class TicketImprocedente implements TipoDeTicket {

    private static TicketImprocedente ticketImprocedente;

    private TicketImprocedente() {}

    public static TicketImprocedente getTicketImprocedente() {
        if (ticketImprocedente == null) {
            ticketImprocedente = new TicketImprocedente();
        }
        return ticketImprocedente;
    }
}
