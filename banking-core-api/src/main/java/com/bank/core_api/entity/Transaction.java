package com.bank.core_api.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "transactions")
@Data
public class Transaction {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private TransactionType type; // DEPOSIT / WITHDRAW / TRANSFER

	private BigDecimal amount;

	private LocalDateTime timestamp;

	private String status;
	
	private String referenceNumber;

	@ManyToOne
	@JoinColumn(name = "account_id")
	private Account account;
}
