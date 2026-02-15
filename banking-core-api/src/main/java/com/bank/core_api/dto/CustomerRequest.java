package com.bank.core_api.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CustomerRequest {

	@NotBlank(message = "Customer name is required")
	@Size(min = 3, max = 50, message = "Name must be between 3 and 50 characters")
	private String name;

	@NotBlank(message = "Email is required")
	@Email(message = "Invalid email format")
	private String email;

	@NotBlank(message = "Phone number is required")
	@Pattern(regexp = "^[6-9]\\d{9}$", message = "Phone number must be a valid 10-digit Indian number")
	private String phone;

	@NotBlank(message = "Address is required")
	@Size(min = 5, max = 200, message = "Address must be between 10 and 200 characters")
	private String address;

	@NotNull(message = "KYC verification status is required")
	private Boolean kycVerified;
}
