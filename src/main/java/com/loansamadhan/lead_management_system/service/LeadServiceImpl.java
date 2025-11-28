package com.loansamadhan.lead_management_system.service;

import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import com.loansamadhan.lead_management_system.dto.LeadRequestDTO;
import com.loansamadhan.lead_management_system.dto.LeadResponseDTO;
import com.loansamadhan.lead_management_system.entity.Lead;
import com.loansamadhan.lead_management_system.exception.DuplicateResourceException;
import com.loansamadhan.lead_management_system.exception.ResourceNotFoundException;
import com.loansamadhan.lead_management_system.respository.LeadRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class LeadServiceImpl implements LeadService {

	private final LeadRepository leadRepository;
	
	@Override
	public LeadResponseDTO createLead(LeadRequestDTO dto) {
		
		leadRepository.findByPhone(dto.getPhone()).ifPresent(existing ->{
			throw new DuplicateResourceException("Phone number already exists");
		});
		
		Lead lead = new Lead();
		BeanUtils.copyProperties(dto, lead); // DTO -> Entity
		
		Lead saved = leadRepository.save(lead);
		
		return toDTO(saved);
		
	}

	@Override
	public List<LeadResponseDTO> getAllLeads() {
		return leadRepository.findAll()
				.stream()
				.map(this::toDTO)
				.toList();
	}

	@Override
	public LeadResponseDTO getByPhone(String phone) {
		Lead lead = leadRepository.findByPhone(phone)
				.orElseThrow(()-> new ResourceNotFoundException("Lead not found"));

				
				return toDTO(lead);
	}


    @Override
    public LeadResponseDTO updateStatus(Long id, String status) {
        Lead lead = leadRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Lead not found"));

        lead.setStatus(status);
        Lead updated = leadRepository.save(lead);
        return toDTO(updated);
    }

    @Override
    public void deleteLead(Long id) {
        leadRepository.deleteById(id);
    }

    private LeadResponseDTO toDTO(Lead lead) {
        LeadResponseDTO dto = new LeadResponseDTO();
        BeanUtils.copyProperties(lead, dto); // Entity → DTO
        return dto;
    }

}
