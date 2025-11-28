package com.loansamadhan.lead_management_system.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class LeadResponseDTO {
	private Long id;
    private String name;
    private String phone;
    private String email;
    private String city;
    private Double loanAmount;
    private String loanType;
    private String leadSource;
    private String status;
    private LocalDateTime createdAt;
}
