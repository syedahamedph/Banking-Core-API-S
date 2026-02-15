package com.bank.core_api.service;

	import java.util.List;

import com.bank.core_api.dto.TransactionDepositRequest;
import com.bank.core_api.dto.TransactionDepositResponse;
import com.bank.core_api.dto.TransactionRequest;
import com.bank.core_api.dto.TransactionResponse;

public interface TransactionService {

	TransactionDepositResponse deposit(TransactionDepositRequest request);

	TransactionDepositResponse withdraw(TransactionDepositRequest request);

	TransactionResponse transfer(TransactionRequest request);

	List<TransactionResponse> getTransactionHistory(String accountNumber);
}
