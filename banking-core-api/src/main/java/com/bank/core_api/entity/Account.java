package com.bank.core_api.entity;

import java.math.BigDecimal;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "accounts")
@Data
public class Account {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String accountNumber;

	private String accountType; // SAVINGS / CURRENT

	private BigDecimal balance;

	private String status; // ACTIVE / FROZEN / CLOSED

	@ManyToOne
	@JoinColumn(name = "customer_id")
	private Customer customer;
}
