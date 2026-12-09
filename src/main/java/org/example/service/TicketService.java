package org.example.service;

import org.example.model.Ticket;
import java.util.List;

public interface TicketService {

    Ticket createTicket(Ticket ticket);

    Ticket getTicketById(int id);

    List<Ticket> getAllTickets();

    Ticket updateTicket(Ticket ticket);

    boolean deleteTicket(int id);
}