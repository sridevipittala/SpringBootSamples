package com.customerapi.dto;

import org.springframework.stereotype.Component;

@Component
public class CustomerDTO {

	private long id;

	private int age;

	private String name;

	private String address;

	private String email;

	public CustomerDTO() {

	}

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
