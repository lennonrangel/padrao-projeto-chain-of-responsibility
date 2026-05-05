package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TicketTest {

    SuporteGerente suporteGerente;
    SuporteEspecialista suporteEspecialista;
    SuporteTecnico suporteTecnico;
    SuporteAtendente suporteAtendente;

    @BeforeEach
    void setUp() {
        suporteGerente = new SuporteGerente(null);
        suporteEspecialista = new SuporteEspecialista(suporteGerente);
        suporteTecnico = new SuporteTecnico(suporteEspecialista);
        suporteAtendente = new SuporteAtendente(suporteTecnico);
    }

    @Test
    void deveRetornarAtendenteParaResolverTicketNivelUm() {
        assertEquals("Atendente", suporteAtendente.resolverTicket(new Ticket(TicketNivelUm.getTicketNivelUm())));
    }

    @Test
    void deveRetornarTecnicoParaResolverTicketNivelDois() {
        assertEquals("Tecnico", suporteAtendente.resolverTicket(new Ticket(TicketNivelDois.getTicketNivelDois())));
    }

    @Test
    void deveRetornarEspecialistaParaResolverTicketNivelTres() {
        assertEquals("Especialista", suporteAtendente.resolverTicket(new Ticket(TicketNivelTres.getTicketNivelTres())));
    }

    @Test
    void deveRetornarGerenteParaResolverTicketNivelQuatro() {
        assertEquals("Gerente", suporteAtendente.resolverTicket(new Ticket(TicketNivelQuatro.getTicketNivelQuatro())));
    }

    @Test
    void deveRetornarTicketAbertoIncorretamenteParaTicketImprocedente() {
        assertEquals("Ticket aberto incorretamente", suporteAtendente.resolverTicket(new Ticket(TicketImprocedente.getTicketImprocedente())));
    }
}
