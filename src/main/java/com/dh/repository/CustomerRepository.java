package com.dh.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dh.entity.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Integer>{
	
	public Customer findByEmail(String email);

}
