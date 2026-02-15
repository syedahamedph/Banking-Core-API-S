package com.bank.core_api.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.bank.core_api.entity.TransactionType;

import lombok.Data;

@Data
public class TransactionDepositResponse {

	private String referenceNumber;
	private BigDecimal amount;
	private TransactionType type; // DEPOSIT / WITHDRAW / TRANSFER
	private LocalDateTime timestamp;

}
