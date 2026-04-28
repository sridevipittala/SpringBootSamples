package com.customerapi.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

public class CustomerDTO {
	
	private long id;
	
	@Min(value=0,message="Age should be greater than zero")
	private int age;

	@NotNull(message="Customer name is required....")
	@NotEmpty(message="Customer should not be empty....")
	private String name;

	@NotNull(message="Customer address is required....")
	@NotEmpty(message="Customer address should not be empty....")
	private String address;

	@Email(message="Email is invalid format")
	private String email;

	public CustomerDTO() {}

	public CustomerDTO(int age, String name, String address, String email) {
		this.age = age;
		this.name = name;
		this.address = address;
		this.email = email;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}
}
