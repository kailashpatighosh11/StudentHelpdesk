package com.shadowfox.helpdesk.service;

import com.shadowfox.helpdesk.enums.*;
import com.shadowfox.helpdesk.model.*;
import java.util.*;

public class TicketService {
    private final List<Ticket> tickets = new ArrayList<>();
    private int nextTicketId = 1001;

    public Ticket createTicket(User user, String title, String description, Category category, Priority priority) {
        Ticket ticket = new Ticket(nextTicketId, user, title, description, category, priority);
        tickets.add(ticket);
        nextTicketId++;
        return ticket;
    }
    public List<Ticket> getAllTickets() { return Collections.unmodifiableList(tickets); }
    public Optional<Ticket> findTicketById(int id) {
        return tickets.stream().filter(t -> t.getId() == id).findFirst();
    }
    public List<Ticket> searchTickets(String keyword) {
        if (keyword == null || keyword.isBlank()) return List.of();
        String q = keyword.trim().toLowerCase();
        List<Ticket> result = new ArrayList<>();
        for (Ticket t : tickets) {
            if (t.getTitle().toLowerCase().contains(q) || t.getDescription().toLowerCase().contains(q)
                    || t.getRequester().getName().toLowerCase().contains(q)) result.add(t);
        }
        return result;
    }
    public void updateTicket(int id, String title, String description) {
        Ticket t = required(id); ensureNotClosed(t); t.updateDetails(title, description);
    }
    public void updateCategory(int id, Category category) {
        Ticket t = required(id); ensureNotClosed(t); t.setCategory(category);
    }
    public void updatePriority(int id, Priority priority) {
        Ticket t = required(id); ensureNotClosed(t); t.setPriority(priority);
    }
    public void changeStatus(int id, TicketStatus next) {
        Ticket t = required(id);
        TicketStatus current = t.getStatus();
        boolean allowed = (current == TicketStatus.OPEN && next == TicketStatus.IN_PROGRESS)
                || (current == TicketStatus.IN_PROGRESS && next == TicketStatus.RESOLVED)
                || (current == TicketStatus.RESOLVED && next == TicketStatus.CLOSED);
        if (!allowed) throw new IllegalStateException("Invalid transition: " + current + " -> " + next
                + ". Follow OPEN -> IN_PROGRESS -> RESOLVED -> CLOSED.");
        t.setStatus(next);
    }
    public void resolveTicket(int id) { changeStatus(id, TicketStatus.RESOLVED); }
    public void closeTicket(int id) { changeStatus(id, TicketStatus.CLOSED); }
    private Ticket required(int id) {
        return findTicketById(id).orElseThrow(() -> new IllegalArgumentException("No ticket found with ID " + id + "."));
    }
    private void ensureNotClosed(Ticket t) {
        if (t.getStatus() == TicketStatus.CLOSED) throw new IllegalStateException("A closed ticket cannot be modified.");
    }
}
