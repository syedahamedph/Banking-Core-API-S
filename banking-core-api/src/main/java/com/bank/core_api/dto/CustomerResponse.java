package com.bank.core_api.dto;

import lombok.Data;

@Data
public class CustomerResponse {

	private Long id;
	private String name;
	private String email;
	private String phone;
	private String address;
	private boolean kycVerified;

}
