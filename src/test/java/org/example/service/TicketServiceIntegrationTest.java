
package org.example.service;

import org.example.model.Ticket;
import org.example.repository.InMemoryTicketRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class TicketServiceIntegrationTest {

    private TicketServiceImpl service;

    @BeforeEach
    void setUp() {
        InMemoryTicketRepository repository =
                new InMemoryTicketRepository();

        service = new TicketServiceImpl(repository);
    }

    @Test
    void createAndRetrieveTicket() {
        Ticket ticket = new Ticket(1, "Login issue", "OPEN");

        service.createTicket(ticket);

        Ticket result = service.getTicketById(1);

        assertNotNull(result);
        assertEquals("Login issue", result.getTitle());
        assertEquals("OPEN", result.getStatus());
    }

    @Test
    void createAndRetrieveAllTickets() {
        Ticket ticket1 = new Ticket(1, "Login issue", "OPEN");
        Ticket ticket2 = new Ticket(2, "Payment issue", "CLOSED");

        service.createTicket(ticket1);
        service.createTicket(ticket2);

        List<Ticket> result = service.getAllTickets();

        assertEquals(2, result.size());
    }

    @Test
    void updateAndRetrieveTicket() {
        Ticket original = new Ticket(1, "Old title", "OPEN");
        Ticket updated = new Ticket(1, "New title", "CLOSED");

        service.createTicket(original);
        service.updateTicket(updated);

        Ticket result = service.getTicketById(1);

        assertEquals("New title", result.getTitle());
        assertEquals("CLOSED", result.getStatus());
    }

    @Test
    void deleteTicketAndCheckItDoesNotExist() {
        Ticket ticket = new Ticket(1, "Login issue", "OPEN");

        service.createTicket(ticket);

        boolean deleted = service.deleteTicket(1);

        assertTrue(deleted);
        assertNull(service.getTicketById(1));
    }

    @Test
    void createDuplicateTicketShouldThrowException() {
        Ticket ticket = new Ticket(1, "Login issue", "OPEN");

        service.createTicket(ticket);

        assertThrows(
                IllegalArgumentException.class,
                () -> service.createTicket(ticket)
        );
    }
}
