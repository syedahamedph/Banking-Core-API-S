package com.bank.core_api.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.bank.core_api.dto.CustomerRequest;
import com.bank.core_api.dto.CustomerResponse;
import com.bank.core_api.service.CustomerService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

	private final CustomerService customerService;

	public CustomerController(CustomerService customerService) {
		this.customerService = customerService;
	}

	// ✅ Create Customer
	@PostMapping
	public ResponseEntity<CustomerResponse> createCustomer(@Valid @RequestBody CustomerRequest request) {

		CustomerResponse response = customerService.createCustomer(request);
		return new ResponseEntity<>(response, HttpStatus.CREATED);
	}

	// ✅ Update Customer
	@PutMapping("/{id}")
	public ResponseEntity<CustomerResponse> updateCustomer(@PathVariable Long id,
			@Valid @RequestBody CustomerRequest request) {

		CustomerResponse response = customerService.updateCustomer(id, request);
		return ResponseEntity.ok(response);
	}

	// ✅ Get Customer By ID
	@GetMapping("/{id}")
	public ResponseEntity<CustomerResponse> getCustomerById(@PathVariable Long id) {

		CustomerResponse response = customerService.getCustomerById(id);
		return ResponseEntity.ok(response);
	}

	// ✅ Update KYC Status
	@PatchMapping("/{id}/kyc")
	public ResponseEntity<CustomerResponse> updateKycStatus(@PathVariable Long id, @RequestParam Boolean kycStatus) {

		CustomerResponse response = customerService.updateKycStatus(id, kycStatus);
		return ResponseEntity.ok(response);
	}

}
