package org.example.repository;

import org.example.model.Ticket;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryTicketRepository implements TicketRepository {

    private final Map<Integer, Ticket> ticketDB =
            new ConcurrentHashMap<>();

    @Override
    public Ticket save(Ticket ticket) {
        ticketDB.put(ticket.getId(), ticket);
        return ticket;
    }

    @Override
    public Ticket findById(int id) {
        return ticketDB.get(id);
    }

    @Override
    public List<Ticket> findAll() {
        return new ArrayList<>(ticketDB.values());
    }

    @Override
    public boolean deleteById(int id) {
        return ticketDB.remove(id) != null;
    }
}