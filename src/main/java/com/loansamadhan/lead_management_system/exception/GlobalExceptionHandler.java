package com.loansamadhan.lead_management_system.exception;

import java.time.LocalDateTime;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

	// 404 - Lead not found
	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<?> handleNotFound(ResourceNotFoundException ex) {
		return ResponseEntity.status(HttpStatus.NOT_FOUND)
				.body(Map.of("timestamp", LocalDateTime.now(), "status", 404, "error", ex.getMessage()));
	}

	// 409 - Duplicate phone
	@ExceptionHandler(DuplicateResourceException.class)
	public ResponseEntity<?> handlerDuplicate(DuplicateResourceException ex) {
		return ResponseEntity.status(HttpStatus.CONFLICT)
				.body(Map.of("timestamp", LocalDateTime.now(), "status", 409, "error", ex.getMessage()));
	}

	// 400 – Validation errors
	@ExceptionHandler(org.springframework.web.bind.MethodArgumentNotValidException.class)
	public ResponseEntity<?> handleValidationErrors(MethodArgumentNotValidException ex) {

		String message = ex.getBindingResult().getFieldErrors().stream().findFirst()
				.map(err -> err.getField() + ": " + err.getDefaultMessage()).orElse("Validation error");

		return ResponseEntity.status(HttpStatus.BAD_REQUEST)
				.body(Map.of("timestamp", LocalDateTime.now(), "status", 400, "error", message));
	}

	// 500 – Any other exception
	@ExceptionHandler(Exception.class)
	public ResponseEntity<?> handleGeneral(Exception ex) {
		return ResponseEntity.status(500)
				.body(Map.of("timestamp", LocalDateTime.now(), "status", 500, "error", ex.getMessage()));
	}
}
