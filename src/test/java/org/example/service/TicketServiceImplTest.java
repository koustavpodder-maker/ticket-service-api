
package org.example.service;

import org.example.model.Ticket;
import org.example.repository.TicketRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class TicketServiceImplTest {

    private TicketRepository repository;
    private TicketServiceImpl service;

    @BeforeEach
    void setUp() {
        repository = mock(TicketRepository.class);
        service = new TicketServiceImpl(repository);
    }

    @Test
    void createTicket_shouldSaveTicket() {
        Ticket ticket = new Ticket(1, "Login issue", "OPEN");

        when(repository.findById(1)).thenReturn(null);
        when(repository.save(ticket)).thenReturn(ticket);

        Ticket result = service.createTicket(ticket);

        assertSame(ticket, result);
        verify(repository).save(ticket);
    }

    @Test
    void createTicket_shouldThrowExceptionWhenTicketAlreadyExists() {
        Ticket ticket = new Ticket(1, "Login issue", "OPEN");

        when(repository.findById(1)).thenReturn(ticket);

        assertThrows(
                IllegalArgumentException.class,
                () -> service.createTicket(ticket)
        );

        verify(repository, never()).save(any(Ticket.class));
    }

    @Test
    void createTicket_shouldRejectNullTicket() {
        assertThrows(
                IllegalArgumentException.class,
                () -> service.createTicket(null)
        );

        verifyNoInteractions(repository);
    }

    @Test
    void getTicketById_shouldReturnTicket() {
        Ticket ticket = new Ticket(1, "Login issue", "OPEN");

        when(repository.findById(1)).thenReturn(ticket);

        Ticket result = service.getTicketById(1);

        assertSame(ticket, result);
    }

    @Test
    void getAllTickets_shouldReturnAllTickets() {
        Ticket ticket1 = new Ticket(1, "Login issue", "OPEN");
        Ticket ticket2 = new Ticket(2, "Payment issue", "CLOSED");

        when(repository.findAll()).thenReturn(
                java.util.List.of(ticket1, ticket2)
        );

        var result = service.getAllTickets();

        assertEquals(2, result.size());
        verify(repository).findAll();
    }

    @Test
    void updateTicket_shouldUpdateExistingTicket() {
        Ticket existing = new Ticket(1, "Old title", "OPEN");
        Ticket updated = new Ticket(1, "New title", "CLOSED");

        when(repository.findById(1)).thenReturn(existing);
        when(repository.save(updated)).thenReturn(updated);

        Ticket result = service.updateTicket(updated);

        assertSame(updated, result);
        verify(repository).save(updated);
    }

    @Test
    void updateTicket_shouldReturnNullWhenTicketDoesNotExist() {
        Ticket ticket = new Ticket(1, "Login issue", "OPEN");

        when(repository.findById(1)).thenReturn(null);

        Ticket result = service.updateTicket(ticket);

        assertNull(result);
        verify(repository, never()).save(any(Ticket.class));
    }

    @Test
    void deleteTicket_shouldReturnTrueWhenDeleted() {
        when(repository.deleteById(1)).thenReturn(true);

        boolean result = service.deleteTicket(1);

        assertTrue(result);
        verify(repository).deleteById(1);
    }
}
