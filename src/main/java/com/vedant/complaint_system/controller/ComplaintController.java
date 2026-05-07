package com.vedant.complaint_system.controller;

import com.vedant.complaint_system.model.Complaint;
import com.vedant.complaint_system.service.ComplaintService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/complaints")
@CrossOrigin
public class ComplaintController {

    @Autowired
    private ComplaintService service;

    @PostMapping
    public Complaint create(@RequestBody Complaint complaint) {
        return service.createComplaint(complaint);
    }

    @GetMapping("/{ticketId}")
    public Complaint get(@PathVariable String ticketId) {
        return service.getByTicketId(ticketId);
    }

    @PutMapping("/{ticketId}")
    public Complaint update(@PathVariable String ticketId,
                            @RequestParam String status) {
        return service.updateStatus(ticketId, status);
    }

    @GetMapping
    public List<Complaint> getAll() {
        return service.getAll();
    }
}