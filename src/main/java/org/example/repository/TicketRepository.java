package org.example.repository;

import org.example.model.Ticket;
import java.util.List;

public interface TicketRepository {

    Ticket save(Ticket ticket);

    Ticket findById(int id);

    List<Ticket> findAll();

    boolean deleteById(int id);
}
