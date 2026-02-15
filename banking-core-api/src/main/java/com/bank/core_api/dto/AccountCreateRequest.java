package com.bank.core_api.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class AccountCreateRequest {

	@NotBlank(message = "Account type is required")
	@Pattern(regexp = "SAVINGS|CURRENT", message = "Account type must be either SAVINGS or CURRENT")
	private String accountType;

	@NotNull(message = "Initial balance is required")
	@DecimalMin(value = "0.0", inclusive = true, message = "Balance cannot be negative")
	private BigDecimal balance;

	@NotNull(message = "Customer ID is required")
	private Long customerId;

}
