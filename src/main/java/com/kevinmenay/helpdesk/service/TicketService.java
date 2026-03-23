package com.kevinmenay.helpdesk.service;

import com.kevinmenay.helpdesk.model.Ticket;
import com.kevinmenay.helpdesk.repository.TicketRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class TicketService {

    private final TicketRepository ticketRepository;

    public List<Ticket> getAllTickets() {
        return ticketRepository.findAll();
    }

    public Optional<Ticket> getTicketById(Long id) {
        return ticketRepository.findById(id);
    }

    public Ticket createTicket(Ticket ticket) {
        ticket.setStatus(Ticket.Status.OPEN);
        return ticketRepository.save(ticket);
    }

    public Optional<Ticket> updateTicket(Long id, Ticket updated) {
        return ticketRepository.findById(id).map(existing -> {
            if (updated.getTitle() != null) existing.setTitle(updated.getTitle());
            if (updated.getDescription() != null) existing.setDescription(updated.getDescription());
            if (updated.getPriority() != null) existing.setPriority(updated.getPriority());
            if (updated.getStatus() != null) existing.setStatus(updated.getStatus());
            if (updated.getAssignedTo() != null) existing.setAssignedTo(updated.getAssignedTo());
            if (updated.getCategory() != null) existing.setCategory(updated.getCategory());
            return ticketRepository.save(existing);
        });
    }

    public Optional<Ticket> assignTicket(Long id, String technicianName) {
        return ticketRepository.findById(id).map(ticket -> {
            ticket.setAssignedTo(technicianName);
            ticket.setStatus(Ticket.Status.IN_PROGRESS);
            return ticketRepository.save(ticket);
        });
    }

    public Optional<Ticket> closeTicket(Long id) {
        return ticketRepository.findById(id).map(ticket -> {
            ticket.setStatus(Ticket.Status.CLOSED);
            return ticketRepository.save(ticket);
        });
    }

    public boolean deleteTicket(Long id) {
        if (ticketRepository.existsById(id)) {
            ticketRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public List<Ticket> getTicketsByStatus(Ticket.Status status) {
        return ticketRepository.findByStatus(status);
    }

    public List<Ticket> getTicketsByPriority(Ticket.Priority priority) {
        return ticketRepository.findByPriority(priority);
    }

    public List<Ticket> getTicketsByAssignee(String assignedTo) {
        return ticketRepository.findByAssignedTo(assignedTo);
    }

    public List<Ticket> getOpenTicketsByPriority() {
        return ticketRepository.findOpenByPriorityOrder();
    }

    public Map<String, Long> getTicketStats() {
        return Map.of(
            "open", ticketRepository.countByStatus(Ticket.Status.OPEN),
            "inProgress", ticketRepository.countByStatus(Ticket.Status.IN_PROGRESS),
            "resolved", ticketRepository.countByStatus(Ticket.Status.RESOLVED),
            "closed", ticketRepository.countByStatus(Ticket.Status.CLOSED),
            "total", ticketRepository.count()
        );
    }
}
