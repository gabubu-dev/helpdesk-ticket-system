package com.kevinmenay.helpdesk.repository;

import com.kevinmenay.helpdesk.model.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TicketRepository extends JpaRepository<Ticket, Long> {

    List<Ticket> findByStatus(Ticket.Status status);

    List<Ticket> findByPriority(Ticket.Priority priority);

    List<Ticket> findByAssignedTo(String assignedTo);

    List<Ticket> findByReporterEmail(String email);

    List<Ticket> findByCategory(String category);

    @Query("SELECT t FROM Ticket t WHERE t.status != 'CLOSED' ORDER BY " +
           "CASE t.priority WHEN 'CRITICAL' THEN 1 WHEN 'HIGH' THEN 2 WHEN 'MEDIUM' THEN 3 ELSE 4 END")
    List<Ticket> findOpenByPriorityOrder();

    @Query("SELECT COUNT(t) FROM Ticket t WHERE t.status = :status")
    Long countByStatus(Ticket.Status status);
}
