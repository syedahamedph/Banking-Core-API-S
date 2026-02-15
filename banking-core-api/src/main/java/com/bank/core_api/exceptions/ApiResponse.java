package com.bank.core_api.exceptions;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;

import lombok.Data;

@Data
public class ApiResponse {

	private String message;
	private HttpStatus httpStatus;
	private LocalDateTime localDateTime;

}
