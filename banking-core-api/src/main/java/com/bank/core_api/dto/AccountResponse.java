package com.bank.core_api.dto;

import java.math.BigDecimal;

import com.bank.core_api.entity.Customer;

import lombok.Data;

@Data
public class AccountResponse {

	private Long id;

	private String accountNumber;

	private String accountType; // SAVINGS / CURRENT

	private BigDecimal balance;

	private String status; // ACTIVE / FROZEN / CLOSED

	private Customer customer;

}
