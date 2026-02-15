package com.bank.core_api.serviceImpl;

import java.util.Random;

import org.springframework.stereotype.Service;

import com.bank.core_api.dto.AccountCreateRequest;
import com.bank.core_api.dto.AccountCreateResponse;
import com.bank.core_api.dto.AccountRequest;
import com.bank.core_api.dto.AccountResponse;
import com.bank.core_api.entity.Account;
import com.bank.core_api.entity.AccountStatus;
import com.bank.core_api.entity.Customer;
import com.bank.core_api.repository.AccountRepository;
import com.bank.core_api.repository.CustomerRepository;
import com.bank.core_api.service.AccountService;

@Service
public class AccountServiceImpl implements AccountService {

	private final AccountRepository accountRepository;
	private final CustomerRepository customerRepository;

	public AccountServiceImpl(AccountRepository accountRepository, CustomerRepository customerRepository) {
		this.accountRepository = accountRepository;
		this.customerRepository = customerRepository;
	}

	// ✅ 1. Open Account
	@Override
	public AccountCreateResponse openAccount(AccountCreateRequest request) {

		Customer customer = customerRepository.findById(request.getCustomerId())
				.orElseThrow(() -> new RuntimeException("Customer not found"));

		Account account = new Account();
		account.setCustomer(customer);
		account.setAccountNumber(generateAccountNumber());
		account.setAccountType(request.getAccountType());
		account.setBalance(request.getBalance());
		account.setStatus("ACTIVE");
		Account savedAccount = accountRepository.save(account);
		return toMappingCreateAccount(savedAccount);
	}

	// ✅ 2. Activate Account
	@Override
	public AccountResponse activateAccount(String accountNumber) {

		Account account = accountRepository.findByAccountNumber(accountNumber)
				.orElseThrow(() -> new RuntimeException("Account not found"));

		if (account.getStatus().equals(AccountStatus.CLOSED)) {
			throw new RuntimeException("Closed account cannot be activated");
		}
		account.setStatus("ACTIVE");
		Account updatedStatus = accountRepository.save(account);

		return toMapping(updatedStatus);
	}

	// ✅ 3. Deactivate Account
	@Override
	public AccountResponse deactivateAccount(String accountNumber) {

		Account account = accountRepository.findByAccountNumber(accountNumber)
				.orElseThrow(() -> new RuntimeException("Account not found"));

		if (account.getStatus().equals(AccountStatus.CLOSED)) {
			throw new RuntimeException("Closed account cannot be activated");
		}
		account.setStatus("INACTIVE");
		Account updatedStatus = accountRepository.save(account);

		return toMapping(updatedStatus);
	}

	// ✅ 4. View Balance
	@Override
	public AccountResponse getAccountBalance(String accountNumber) {

		Account account = accountRepository.findByAccountNumber(accountNumber)
				.orElseThrow(() -> new RuntimeException("Account not found"));

		return toMapping(account);
	}

	// ✅ 5. Close Account
	@Override
	public AccountResponse closeAccount(String accountNumber) {

		Account account = accountRepository.findByAccountNumber(accountNumber)
				.orElseThrow(() -> new RuntimeException("Account not found"));

		if (account.getBalance().doubleValue() > 0) {
			throw new RuntimeException("Account balance must be zero before closing");
		}
		account.setStatus("CLOSED");
		Account updatedStatus = accountRepository.save(account);
		return toMapping(updatedStatus);
	}

	// 🔥 Helper Method — Generate Random Account Number
	private String generateAccountNumber() {
		Random random = new Random();
		return String.valueOf(1000000000L + random.nextInt(900000000));
	}

	public Account toEntity(AccountRequest request) {

		Account account = new Account();
		account.setAccountNumber(request.getAccountNumber());
		account.setAccountType(request.getAccountType());
		account.setBalance(request.getBalance());
		account.setStatus(request.getStatus());
		return account;

	}

	public AccountResponse toMapping(Account account) {

		AccountResponse response = new AccountResponse();
		response.setAccountNumber(account.getAccountNumber());
		response.setAccountType(account.getAccountType());
		response.setBalance(account.getBalance());
		response.setStatus(account.getStatus());
		response.setId(account.getId());
		response.setCustomer(account.getCustomer());
		return response;
	}
	
	public AccountCreateResponse toMappingCreateAccount(Account account) {

		AccountCreateResponse response = new AccountCreateResponse();
		response.setAccountNumber(account.getAccountNumber());
		response.setAccountType(account.getAccountType());
		response.setBalance(account.getBalance());
		response.setStatus(account.getStatus());
		response.setCustomerId(account.getCustomer().getId());
		return response;
	}
}
