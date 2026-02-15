package com.bank.core_api.dto;

import java.math.BigDecimal;

import com.bank.core_api.entity.TransactionType;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class TransactionRequest {

	@NotNull(message = "Transaction type is required")
	private TransactionType type;

	@NotNull(message = "Amount is required")
	@DecimalMin(value = "1.0", message = "Amount must be greater than 0")
	private BigDecimal amount;

	@NotBlank(message = "From account number is required")
	@Size(min = 10, max = 20, message = "Account number must be between 10 and 20 characters")
	private String fromAccountNumber;

	// Required only for TRANSFER
	private String targetAccountNumber;
	
}
