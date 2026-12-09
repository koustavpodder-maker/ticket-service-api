package org.example.service;

import org.example.model.Ticket;
import org.example.repository.TicketRepository;

import java.util.List;

public class TicketServiceImpl implements TicketService {

    private final TicketRepository repository;

    public TicketServiceImpl(TicketRepository repository) {
        this.repository = repository;
    }

    @Override
    public Ticket createTicket(Ticket ticket) {

        validateTicket(ticket);

        if (repository.findById(ticket.getId()) != null) {
            throw new IllegalArgumentException("Ticket already exists");
        }

        return repository.save(ticket);
    }

    @Override
    public Ticket getTicketById(int id) {
        return repository.findById(id);
    }

    @Override
    public List<Ticket> getAllTickets() {
        return repository.findAll();
    }

    @Override
    public Ticket updateTicket(Ticket ticket) {

        validateTicket(ticket);

        if (repository.findById(ticket.getId()) == null) {
            return null;
        }

        return repository.save(ticket);
    }

    @Override
    public boolean deleteTicket(int id) {
        return repository.deleteById(id);
    }

    private void validateTicket(Ticket ticket) {

        if (ticket == null ||
                ticket.getId() <= 0 ||
                ticket.getTitle() == null ||
                ticket.getTitle().isBlank() ||
                ticket.getStatus() == null ||
                ticket.getStatus().isBlank()) {

            throw new IllegalArgumentException("Invalid ticket data");
        }
    }
}