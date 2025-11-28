package com.loansamadhan.lead_management_system.service;

import java.util.List;

import com.loansamadhan.lead_management_system.dto.LeadRequestDTO;
import com.loansamadhan.lead_management_system.dto.LeadResponseDTO;

public interface LeadService {
	
	LeadResponseDTO createLead(LeadRequestDTO dto);

	List<LeadResponseDTO> getAllLeads();

	LeadResponseDTO getByPhone(String phone);

	LeadResponseDTO updateStatus(Long id, String status);

	void deleteLead(Long id);
}
