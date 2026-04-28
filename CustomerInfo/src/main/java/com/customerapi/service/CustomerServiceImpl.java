package com.customerapi.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.customerapi.customermapper.CustomerMapper;
import com.customerapi.dao.Customer;
import com.customerapi.dto.CustomerDTO;
import com.customerapi.exceptions.AppCustomException;
import com.customerapi.repository.CustomerRepo;

@Service
public class CustomerServiceImpl implements CustomerService {

	@Autowired
	CustomerRepo customerRepo;

	@Override
	public CustomerDTO searchById(Long id) {
		Customer customer = customerRepo.findById(id)
				.orElseThrow(() -> new AppCustomException("Customer with this id" + id + " is not found"));

		return CustomerMapper.mapToDTO(customer);
	}

	@Override
	public List<CustomerDTO> getAllCustomersInfo() {
		return customerRepo.findAll().stream().map(CustomerMapper::mapToDTO).collect(Collectors.toList());
	}

	@Override
	public CustomerDTO addCustomer(CustomerDTO customerDTO) {
		Customer customer = CustomerMapper.mapToDAO(customerDTO);
		return CustomerMapper.mapToDTO(customerRepo.save(customer));
	}

	@Override
	public void deleteCustomerById(Long id) {
		customerRepo.deleteById(id);
	}

	@Override
	public CustomerDTO updateCustomer(Long id, CustomerDTO customerDTO) {
		Customer customer = customerRepo.findById(id)
				.orElseThrow(() -> new AppCustomException("Customer with this id" + id + " is not found"));

		customer.setId(customerDTO.getId());
		customer.setName(customerDTO.getName());
		customer.setEmail(customerDTO.getEmail());
		customer.setAddress(customerDTO.getAddress());
		customer.setAge(customerDTO.getAge());

		return CustomerMapper.mapToDTO(customerRepo.save(customer));

	}

}
