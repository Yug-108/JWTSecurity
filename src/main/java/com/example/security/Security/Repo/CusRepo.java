package com.example.security.Security.Repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.security.Security.Entity.Customer;

public interface CusRepo extends JpaRepository<Customer , Integer>{

	public Customer findByEmail(String email);
}
