package org.example.servlet;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.example.model.Ticket;
import org.example.service.TicketService;
import org.example.config.AppConfig;

import java.io.IOException;
import java.util.List;

@WebServlet("/tickets")
public class TicketServlet extends HttpServlet {

    private final TicketService ticketService;

    public TicketServlet() {
        this.ticketService = AppConfig.getTicketService();
    }

    // CREATE
    @Override
    public void doPost(HttpServletRequest req,
                       HttpServletResponse res) throws IOException {

        res.setContentType("application/json");

        try {
            int id = Integer.parseInt(req.getParameter("id"));
            String title = req.getParameter("title");
            String status = req.getParameter("status");

            Ticket ticket = new Ticket(id, title, status);
            Ticket created = ticketService.createTicket(ticket);

            res.setStatus(201);
            res.getWriter().write(ticketToJson(created));

        } catch (IllegalArgumentException e) {
            res.setStatus(400);
            res.getWriter().write(
                    "{\"message\":\"Invalid ticket data\"}"
            );
        }
    }

    // READ
    @Override
    public void doGet(HttpServletRequest req,
                      HttpServletResponse res) throws IOException {

        res.setContentType("application/json");

        String idParam = req.getParameter("id");

        if (idParam == null) {
            List<Ticket> tickets = ticketService.getAllTickets();

            res.setStatus(200);
            res.getWriter().write(ticketsToJson(tickets));
            return;
        }

        try {
            int id = Integer.parseInt(idParam);
            Ticket ticket = ticketService.getTicketById(id);

            if (ticket == null) {
                res.setStatus(404);
                res.getWriter().write(
                        "{\"message\":\"Ticket not found\"}"
                );
                return;
            }

            res.setStatus(200);
            res.getWriter().write(ticketToJson(ticket));

        } catch (NumberFormatException e) {
            res.setStatus(400);
            res.getWriter().write(
                    "{\"message\":\"Invalid ticket ID\"}"
            );
        }
    }

    // UPDATE
    @Override
    public void doPut(HttpServletRequest req,
                      HttpServletResponse res) throws IOException {

        res.setContentType("application/json");

        try {
            int id = Integer.parseInt(req.getParameter("id"));
            String title = req.getParameter("title");
            String status = req.getParameter("status");

            Ticket ticket = new Ticket(id, title, status);
            Ticket updated = ticketService.updateTicket(ticket);

            if (updated == null) {
                res.setStatus(404);
                res.getWriter().write(
                        "{\"message\":\"Ticket not found\"}"
                );
                return;
            }

            res.setStatus(200);
            res.getWriter().write(ticketToJson(updated));

        } catch (IllegalArgumentException e) {
            res.setStatus(400);
            res.getWriter().write(
                    "{\"message\":\"Invalid ticket data\"}"
            );
        }
    }

    // DELETE
    @Override
    public void doDelete(HttpServletRequest req,
                         HttpServletResponse res) throws IOException {

        res.setContentType("application/json");

        try {
            int id = Integer.parseInt(req.getParameter("id"));

            boolean deleted = ticketService.deleteTicket(id);

            if (!deleted) {
                res.setStatus(404);
                res.getWriter().write(
                        "{\"message\":\"Ticket not found\"}"
                );
                return;
            }

            res.setStatus(200);
            res.getWriter().write(
                    "{\"message\":\"Ticket deleted successfully\"}"
            );

        } catch (NumberFormatException e) {
            res.setStatus(400);
            res.getWriter().write(
                    "{\"message\":\"Invalid ticket ID\"}"
            );
        }
    }

    // SINGLE TICKET TO JSON
    private String ticketToJson(Ticket ticket) {

        return "{\n" +
                "  \"id\": " + ticket.getId() + ",\n" +
                "  \"title\": \"" + escapeJson(ticket.getTitle()) + "\",\n" +
                "  \"status\": \"" + escapeJson(ticket.getStatus()) + "\"\n" +
                "}";
    }

    // LIST OF TICKETS TO JSON
    private String ticketsToJson(List<Ticket> tickets) {

        StringBuilder sb = new StringBuilder();
        sb.append("[");

        for (int i = 0; i < tickets.size(); i++) {
            sb.append(ticketToJson(tickets.get(i)));

            if (i < tickets.size() - 1) {
                sb.append(",");
            }
        }

        sb.append("]");
        return sb.toString();
    }

    // ESCAPE JSON STRINGS
    private String escapeJson(String value) {

        StringBuilder sb = new StringBuilder();

        for (char c : value.toCharArray()) {
            switch (c) {
                case '"' -> sb.append("\\\"");
                case '\\' -> sb.append("\\\\");
                case '\n' -> sb.append("\\n");
                case '\r' -> sb.append("\\r");
                case '\t' -> sb.append("\\t");
                default -> {
                    if (c < 0x20) {
                        sb.append(String.format("\\u%04x", (int) c));
                    } else {
                        sb.append(c);
                    }
                }
            }
        }

        return sb.toString();
    }
}