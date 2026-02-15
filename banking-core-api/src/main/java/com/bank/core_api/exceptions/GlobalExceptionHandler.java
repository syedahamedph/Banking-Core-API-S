package com.bank.core_api.exceptions;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(RuntimeException.class)
	public ResponseEntity<ApiResponse> handleRuntime(RuntimeException ex) {

		ApiResponse response = new ApiResponse();
		response.setHttpStatus(HttpStatus.NOT_FOUND);
		response.setLocalDateTime(LocalDateTime.now());
		response.setMessage(ex.getMessage());

		return ResponseEntity.ok(response);
	}

	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ApiResponse> handleValidation(MethodArgumentNotValidException ex) {

		ApiResponse response = new ApiResponse();
		response.setHttpStatus(HttpStatus.BAD_REQUEST);
		response.setLocalDateTime(LocalDateTime.now());
		response.setMessage(ex.getMessage());

		return ResponseEntity.ok(response);
	}
	
	@ExceptionHandler(CustomerNotFoundException.class)
	public ResponseEntity<ApiResponse> handleCustomerNotFoundException(CustomerNotFoundException ex) {

		ApiResponse response = new ApiResponse();
		response.setHttpStatus(HttpStatus.NOT_FOUND);
		response.setLocalDateTime(LocalDateTime.now());
		response.setMessage(ex.getMessage());

		return ResponseEntity.ok(response);
	}
	
	@ExceptionHandler(Exception.class)
	public ResponseEntity<ApiResponse> handleCustomerNotFoundException(Exception ex) {

		ApiResponse response = new ApiResponse();
		response.setHttpStatus(HttpStatus.INTERNAL_SERVER_ERROR);
		response.setLocalDateTime(LocalDateTime.now());
		response.setMessage(ex.getMessage());
		return ResponseEntity.ok(response);
	}
	
	
}
