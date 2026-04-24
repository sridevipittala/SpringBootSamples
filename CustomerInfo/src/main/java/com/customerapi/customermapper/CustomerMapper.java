package com.customerapi.customermapper;

import com.customerapi.dao.Customer;
import com.customerapi.dto.CustomerDTO;

public class CustomerMapper {
	
	public static Customer mapToDAO(CustomerDTO custDto) {
		Customer customer=new Customer();
		customer.setId(custDto.getId());
		customer.setName(custDto.getName());
		customer.setAge(custDto.getAge());
		customer.setEmail(custDto.getEmail());
		customer.setAddress(custDto.getAddress());
		
		return customer;
		
	}
	
	public static CustomerDTO mapToDTO(Customer customer) {
		CustomerDTO customerDTO=new CustomerDTO();
		customerDTO.setId(customer.getId());
		customerDTO.setName(customer.getName());
		customerDTO.setAge(customer.getAge());
		customerDTO.setEmail(customer.getEmail());
		customerDTO.setAddress(customer.getAddress());
		
		return customerDTO;
		
	}

}
