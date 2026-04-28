package com.customerapi.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.customerapi.dto.CustomerDTO;
import com.customerapi.service.CustomerService;

import jakarta.validation.Valid;

@RestController
public class CustomerController {
	
	@Autowired
	private CustomerService customerService;
	
	@PostMapping("/addCustomer")
	public CustomerDTO addCustomer(@Valid @RequestBody CustomerDTO customerDTO) {
		return customerService.addCustomer(customerDTO);		 		
	}
	
	@GetMapping("/allCustomers")
	public List<CustomerDTO> allCustomersInfo() {
		return customerService.getAllCustomersInfo();		 		
	}
	
	@GetMapping("/{id}")
	public CustomerDTO customersInfoById(@PathVariable Long id) {
		return customerService.searchById(id);
	}
	
	@PutMapping("/{id}")
	public CustomerDTO customersInfoUpdateById(@PathVariable Long id,@Valid @RequestBody CustomerDTO customerDTO) {
		return customerService.updateCustomer(id, customerDTO);
	}
	
	@DeleteMapping("/{id}")
	public String deleteCustometById(@PathVariable Long id) {
		customerService.deleteCustomerById(id);
		return "Customer deleted successfully";
		
	}
}
