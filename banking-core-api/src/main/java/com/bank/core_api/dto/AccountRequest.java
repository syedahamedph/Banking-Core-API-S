package com.bank.core_api.dto;


import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data	
public class AccountRequest {

	@NotBlank(message = "Account number is required")
	@Size(min = 10, max = 20, message = "Account number must be between 10 and 20 characters")
	private String accountNumber;

	@NotBlank(message = "Account type is required")
	@Pattern(regexp = "SAVINGS|CURRENT", message = "Account type must be either SAVINGS or CURRENT")
	private String accountType;

	@NotNull(message = "Initial balance is required")
	@DecimalMin(value = "0.0", inclusive = true, message = "Balance cannot be negative")
	private BigDecimal balance;

	@NotBlank(message = "Account status is required")
	@Pattern(regexp = "ACTIVE|FROZEN|CLOSED", message = "Status must be ACTIVE, FROZEN, or CLOSED")
	private String status;

	@NotNull(message = "Customer ID is required")
	private Long customerId;
}
