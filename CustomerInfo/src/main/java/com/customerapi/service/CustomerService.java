package com.customerapi.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.customerapi.dto.CustomerDTO;

@Service
public interface CustomerService {
	
	 public CustomerDTO searchById(Long id);
	 public List<CustomerDTO> getAllCustomersInfo();
	 public CustomerDTO addCustomer(CustomerDTO customerDTO);
	 public void deleteCustomerById(Long id);
	 public CustomerDTO updateCustomer(Long id,CustomerDTO customerDTO);

}
