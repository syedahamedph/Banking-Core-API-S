package com.bank.core_api.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bank.core_api.dto.AccountCreateRequest;
import com.bank.core_api.dto.AccountCreateResponse;
import com.bank.core_api.dto.AccountResponse;
import com.bank.core_api.service.AccountService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/accounts")
@RequiredArgsConstructor
public class AccountController {

	private final AccountService accountService;

	// ✅ 1️⃣ Open Account (Savings / Current)
	@PostMapping("/open")
	public ResponseEntity<AccountCreateResponse> openAccount(@RequestBody AccountCreateRequest request) {

		AccountCreateResponse response = accountService.openAccount(request);
		return ResponseEntity.ok(response);
	}

	// ✅ 2️⃣ Activate Account
	@PutMapping("/{accountNumber}/activate")
	public ResponseEntity<AccountResponse> activateAccount(@PathVariable String accountNumber) {

		AccountResponse response = accountService.activateAccount(accountNumber);
		return ResponseEntity.ok(response);
	}

	// ✅ 3️⃣ Deactivate Account
	@PutMapping("/{accountNumber}/deactivate")
	public ResponseEntity<AccountResponse> deactivateAccount(@PathVariable String accountNumber) {

		AccountResponse response = accountService.deactivateAccount(accountNumber);
		return ResponseEntity.ok(response);
	}

	// ✅ 4️⃣ View Account Balance
	@GetMapping("/{accountNumber}/balance")
	public ResponseEntity<AccountResponse> getAccountBalance(@PathVariable String accountNumber) {

		AccountResponse response = accountService.getAccountBalance(accountNumber);
		return ResponseEntity.ok(response);
	}

	// ✅ 5️⃣ Close Account
	@PutMapping("/{accountNumber}/close")
	public ResponseEntity<AccountResponse> closeAccount(@PathVariable String accountNumber) {

		AccountResponse response = accountService.closeAccount(accountNumber);
		return ResponseEntity.ok(response);
	}
}
