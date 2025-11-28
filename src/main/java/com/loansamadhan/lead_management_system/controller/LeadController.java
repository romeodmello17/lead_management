package com.loansamadhan.lead_management_system.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.loansamadhan.lead_management_system.dto.LeadRequestDTO;
import com.loansamadhan.lead_management_system.dto.LeadResponseDTO;
import com.loansamadhan.lead_management_system.service.LeadService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/leads")
@RequiredArgsConstructor
public class LeadController {

	private final LeadService leadService;

	// Create lead
	@PostMapping
	public ResponseEntity<LeadResponseDTO> create(@Valid @RequestBody LeadRequestDTO dto) {
		LeadResponseDTO saved = leadService.createLead(dto);
		return ResponseEntity.status(201).body(saved);
	}

	// Get all leads
	@GetMapping
	public List<LeadResponseDTO> getAll() {
		return leadService.getAllLeads();
	}

	// Get lead by phone
	@GetMapping("/phone/{phone}")
	public LeadResponseDTO getbyPhone(@PathVariable String phone) {
		return leadService.getByPhone(phone);
	}

	// update status
	@PutMapping("/{id}/status/{status}")
	public LeadResponseDTO updateStatus(@PathVariable Long id, @PathVariable String status) {
		return leadService.updateStatus(id, status);
	}

	// Delete lead
	@DeleteMapping("/{id}")
	public void delete(@PathVariable Long id) {
		leadService.deleteLead(id);
	}
}
