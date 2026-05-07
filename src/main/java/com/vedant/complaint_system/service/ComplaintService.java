package com.vedant.complaint_system.service;

import com.vedant.complaint_system.model.Complaint;
import com.vedant.complaint_system.repository.ComplaintRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ComplaintService {

    @Autowired
    private ComplaintRepository repo;

    public Complaint createComplaint(Complaint complaint) {
        complaint.setTicketId("TICKET-" + System.currentTimeMillis());
        complaint.setStatus("Pending");
        return repo.save(complaint);
    }

    public Complaint getByTicketId(String ticketId) {
        return repo.findByTicketId(ticketId).orElse(null);
    }

    public Complaint updateStatus(String ticketId, String status) {
        Complaint c = repo.findByTicketId(ticketId).orElse(null);
        if (c != null) {
            c.setStatus(status);
            return repo.save(c);
        }
        return null;
    }

    public List<Complaint> getAll() {
        return repo.findAll();
    }
}