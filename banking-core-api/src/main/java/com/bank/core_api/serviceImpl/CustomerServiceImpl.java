package com.bank.core_api.serviceImpl;

import org.springframework.stereotype.Service;

import com.bank.core_api.dto.CustomerRequest;
import com.bank.core_api.dto.CustomerResponse;
import com.bank.core_api.entity.Customer;
import com.bank.core_api.exceptions.CustomerNotFoundException;
import com.bank.core_api.repository.CustomerRepository;
import com.bank.core_api.service.CustomerService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {

	private final CustomerRepository customerRepository;

	// ✅ CREATE CUSTOMER
	@Override
	public CustomerResponse createCustomer(CustomerRequest request) {

		if (customerRepository.existsByEmail(request.getEmail())) {

			throw new CustomerNotFoundException("Customer already Exist with email:-" + request.getEmail());

		}
		Customer customer = toEntity(request);
		Customer customerResponse = customerRepository.save(customer);
		return toResponse(customerResponse);
	}

	// ✅ UPDATE CUSTOMER
	@Override
	public CustomerResponse updateCustomer(Long id, CustomerRequest request) {

		Customer customer = customerRepository.findById(id)
				.orElseThrow(() -> new CustomerNotFoundException("Customer not found"));

		customer.setName(request.getName());
		customer.setEmail(request.getEmail());
		customer.setPhone(request.getPhone());
		customer.setAddress(request.getAddress());
		customer.setKycVerified(request.getKycVerified());

		Customer customerUpdated = customerRepository.save(customer);

		return toResponse(customerUpdated);
	}

	// ✅ VIEW CUSTOMER PROFILE
	@Override
	public CustomerResponse getCustomerById(Long id) {

		Customer customer = customerRepository.findById(id)
				.orElseThrow(() -> new CustomerNotFoundException("Customer not found"));

		return toResponse(customer);
	}

	// ✅ UPDATE KYC STATUS
	@Override
	public CustomerResponse updateKycStatus(Long id, Boolean kycStatus) {

		Customer customer = customerRepository.findById(id)
				.orElseThrow(() -> new CustomerNotFoundException("Customer not found"));

		customer.setKycVerified(kycStatus);
		Customer customerUpdated = customerRepository.save(customer);
		return toResponse(customerUpdated);
	}

	public static Customer toEntity(CustomerRequest request) {

		if (request == null) {
			return null;
		}

		Customer customer = new Customer();

		customer.setName(request.getName());
		customer.setEmail(request.getEmail());
		customer.setPhone(request.getPhone());
		customer.setAddress(request.getAddress());
		customer.setKycVerified(request.getKycVerified());

		return customer;
	}

	// 🔹 Entity → Response
	public static CustomerResponse toResponse(Customer customer) {

		if (customer == null) {
			return null;
		}

		CustomerResponse response = new CustomerResponse();

		response.setId(customer.getId());
		response.setName(customer.getName());
		response.setEmail(customer.getEmail());
		response.setPhone(customer.getPhone());
		response.setAddress(customer.getAddress());
		response.setKycVerified(customer.isKycVerified());

		return response;
	}

}
