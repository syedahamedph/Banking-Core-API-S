package com.bank.core_api.dto;

import java.math.BigDecimal;

import lombok.Data;

@Data
public class AccountCreateResponse {

	private String accountNumber;

	private String accountType; // SAVINGS / CURRENT

	private BigDecimal balance;

	private String status; // ACTIVE / FROZEN / CLOSED

	private Long customerId;
}
