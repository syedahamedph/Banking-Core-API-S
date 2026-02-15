package com.bank.core_api.service;

import com.bank.core_api.dto.AccountCreateRequest;
import com.bank.core_api.dto.AccountCreateResponse;
import com.bank.core_api.dto.AccountResponse;

public interface AccountService {

	AccountCreateResponse openAccount(AccountCreateRequest request);

	AccountResponse activateAccount(String accountNumber);

	AccountResponse deactivateAccount(String accountNumber);

	AccountResponse getAccountBalance(String accountNumber);

	AccountResponse closeAccount(String accountNumber);
}
