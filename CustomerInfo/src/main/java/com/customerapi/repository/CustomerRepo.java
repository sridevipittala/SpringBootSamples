package com.customerapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.customerapi.dao.Customer;

@Repository
public interface CustomerRepo extends JpaRepository<Customer,Long>{

}
