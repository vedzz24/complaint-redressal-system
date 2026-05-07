package com.vedant.complaint_system.repository;

import com.vedant.complaint_system.model.Complaint;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ComplaintRepository extends JpaRepository<Complaint, Long> {
    Optional<Complaint> findByTicketId(String ticketId);
}