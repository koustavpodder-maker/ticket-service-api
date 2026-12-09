package org.example.config;

import org.example.repository.*;
import org.example.service.*;

public class AppConfig {

    private static final TicketRepository repository =
            new InMemoryTicketRepository();

    private static final TicketService ticketService =
            new TicketServiceImpl(repository);

    public static TicketService getTicketService() {
        return ticketService;
    }
}