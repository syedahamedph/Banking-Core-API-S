package com.bank.core_api.service;

import com.bank.core_api.dto.CustomerRequest;
import com.bank.core_api.dto.CustomerResponse;

public interface CustomerService {

	CustomerResponse createCustomer(CustomerRequest request);

	CustomerResponse updateCustomer(Long id, CustomerRequest request);

	CustomerResponse getCustomerById(Long id);

	CustomerResponse updateKycStatus(Long id, Boolean kycStatus);
}
