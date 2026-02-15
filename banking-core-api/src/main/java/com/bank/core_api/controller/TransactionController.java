package com.bank.core_api.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bank.core_api.dto.TransactionDepositRequest;
import com.bank.core_api.dto.TransactionDepositResponse;
import com.bank.core_api.dto.TransactionRequest;
import com.bank.core_api.dto.TransactionResponse;
import com.bank.core_api.service.TransactionService;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

	private final TransactionService transactionService;

	public TransactionController(TransactionService transactionService) {
		this.transactionService = transactionService;
	}

	// ✅ 1️⃣ Deposit Money
	@PostMapping("/deposit")
	public ResponseEntity<TransactionDepositResponse> deposit(@RequestBody TransactionDepositRequest request) {

		TransactionDepositResponse response = transactionService.deposit(request);
		return ResponseEntity.ok(response);
	}

	// ✅ 2️⃣ Withdraw Money
	@PostMapping("/withdraw")
	public ResponseEntity<TransactionDepositResponse> withdraw(@RequestBody TransactionDepositRequest request) {

		TransactionDepositResponse response = transactionService.withdraw(request);
		return ResponseEntity.ok(response);
	}

	// ✅ 3️⃣ Transfer Between Accounts
	@PostMapping("/transfer")
	public ResponseEntity<TransactionResponse> transfer(@RequestBody TransactionRequest request) {

		TransactionResponse response = transactionService.transfer(request);
		return ResponseEntity.ok(response);
	}

	// ✅ 4️⃣ Transaction History
	@GetMapping("/{accountNumber}/history")
	public ResponseEntity<List<TransactionResponse>> getTransactionHistory(@PathVariable String accountNumber) {

		List<TransactionResponse> history = transactionService.getTransactionHistory(accountNumber);

		return ResponseEntity.ok(history);
	}
}
