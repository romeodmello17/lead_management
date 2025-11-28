package com.loansamadhan.lead_management_system.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class LeadRequestDTO {

	@NotBlank
	private String name;

	@NotBlank
	@Pattern(regexp = "^[0-9]{10,15}$", message = "Invalid phone number")
	private String phone;

	private String email;
	private String city;
	private double loanAmount;
	private String loanType;
	private String leadSource;
}
