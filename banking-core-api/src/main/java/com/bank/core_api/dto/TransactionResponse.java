package com.bank.core_api.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.bank.core_api.entity.Account;
import com.bank.core_api.entity.TransactionType;

import lombok.Data;

@Data
public class TransactionResponse {

	private Long id;

	private TransactionType type; // DEPOSIT / WITHDRAW / TRANSFER

	private BigDecimal amount;

	private LocalDateTime timestamp;

	private String status;

	private Account account;
	
	private String referenceNumber;

}
