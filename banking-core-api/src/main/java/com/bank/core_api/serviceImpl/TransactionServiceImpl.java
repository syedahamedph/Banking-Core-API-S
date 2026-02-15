package com.bank.core_api.serviceImpl;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bank.core_api.dto.TransactionDepositRequest;
import com.bank.core_api.dto.TransactionDepositResponse;
import com.bank.core_api.dto.TransactionRequest;
import com.bank.core_api.dto.TransactionResponse;
import com.bank.core_api.entity.Account;
import com.bank.core_api.entity.AccountStatus;
import com.bank.core_api.entity.Transaction;
import com.bank.core_api.entity.TransactionType;
import com.bank.core_api.repository.AccountRepository;
import com.bank.core_api.repository.TransactionRepository;
import com.bank.core_api.service.TransactionService;

@Service
@Transactional
public class TransactionServiceImpl implements TransactionService {

	private final AccountRepository accountRepository;
	private final TransactionRepository transactionRepository;

	public TransactionServiceImpl(AccountRepository accountRepository, TransactionRepository transactionRepository) {
		this.accountRepository = accountRepository;
		this.transactionRepository = transactionRepository;
	}

	private static final BigDecimal DAILY_TRANSFER_LIMIT = new BigDecimal("50000");

	// ✅ 1️⃣ Deposit
	@Override
	public TransactionDepositResponse deposit(TransactionDepositRequest request) {

		Account account = getActiveAccount(request.getAccountNumber());

		account.setBalance(account.getBalance().add(request.getAmount()));
		account.setStatus(account.getStatus());
		accountRepository.save(account);
		Transaction transaction = saveTransaction(account, request.getAmount(), TransactionType.DEPOSIT);

		return mapToDepositeResponse(transaction);
	}

	// ✅ 2️⃣ Withdraw
	@Override
	public TransactionDepositResponse withdraw(TransactionDepositRequest request) {

		Account account = getActiveAccount(request.getAccountNumber());

		if (account.getBalance().compareTo(request.getAmount()) < 0) {
			throw new RuntimeException("Insufficient balance");
		}

		account.setBalance(account.getBalance().subtract(request.getAmount()));
		accountRepository.save(account);

		Transaction transaction = saveTransaction(account, request.getAmount(), TransactionType.WITHDRAW);

		return mapToDepositeResponse(transaction);
	}

	// ✅ 3️⃣ Transfer
	@Override
	public TransactionResponse transfer(TransactionRequest request) {

		Account fromAccount = getActiveAccount(request.getFromAccountNumber());
		Account toAccount = getActiveAccount(request.getTargetAccountNumber());

		// 🔥 Daily Transfer Limit Check
		BigDecimal todayTransferTotal = transactionRepository.getTodayTransferAmount(fromAccount.getId(),
				request.getType(), LocalDate.now().atStartOfDay(), LocalDateTime.now());
		if (todayTransferTotal == null) {
			todayTransferTotal = BigDecimal.ZERO;
		}

		if (todayTransferTotal.add(request.getAmount()).compareTo(DAILY_TRANSFER_LIMIT) > 0) {

			throw new RuntimeException("Daily transfer limit exceeded");
		}

		if (fromAccount.getBalance().compareTo(request.getAmount()) < 0) {
			throw new RuntimeException("Insufficient balance");
		}

		// Deduct from sender
		fromAccount.setBalance(fromAccount.getBalance().subtract(request.getAmount()));
		accountRepository.save(fromAccount);

		// Add to receiver
		toAccount.setBalance(toAccount.getBalance().add(request.getAmount()));
		accountRepository.save(toAccount);

		Transaction transaction = saveTransaction(fromAccount, request.getAmount(), TransactionType.TRANSFER);

		return mapToResponse(transaction);
	}

	// ✅ 4️⃣ Transaction History
	@Override
	public List<TransactionResponse> getTransactionHistory(String accountNumber) {

		Account account = getActiveAccount(accountNumber);

		return transactionRepository.findByAccount(account).stream().map(this::mapToResponse)
				.collect(Collectors.toList());
	}

	// 🔥 Helper Methods

	private Account getActiveAccount(String accountNumber) {

		Account account = accountRepository.findByAccountNumber(accountNumber)
				.orElseThrow(() -> new RuntimeException("Account not found"));

		if (account.getStatus().equals("INACTIVE")) {
			throw new RuntimeException("Account is not active");
		}

		return account;
	}

	private Transaction saveTransaction(Account account, BigDecimal amount, TransactionType type) {

		Transaction transaction = new Transaction();
		transaction.setAccount(account);
		transaction.setAmount(amount);
		transaction.setType(type);
		transaction.setStatus(account.getStatus());
		transaction.setTimestamp(LocalDateTime.now());
		transaction.setReferenceNumber(generateReference());
		return transactionRepository.save(transaction);
	}

	private TransactionResponse mapToResponse(Transaction transaction) {

		TransactionResponse response = new TransactionResponse();
		response.setReferenceNumber(transaction.getReferenceNumber());
		response.setAmount(transaction.getAmount());
		response.setType(transaction.getType());
		response.setTimestamp(transaction.getTimestamp());

		return response;
	}

	private TransactionDepositResponse mapToDepositeResponse(Transaction transaction) {

		TransactionDepositResponse response = new TransactionDepositResponse();
		response.setReferenceNumber(transaction.getReferenceNumber());
		response.setAmount(transaction.getAmount());
		response.setType(transaction.getType());
		response.setTimestamp(transaction.getTimestamp());

		return response;
	}

	private String generateReference() {
		return "TXN" + new Random().nextInt(999999);
	}
}
