package com.loansamadhan.lead_management_system.respository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.loansamadhan.lead_management_system.entity.Lead;

public interface LeadRepository extends JpaRepository<Lead, Long> {

	Optional<Lead> findByPhone(String phone);
}
