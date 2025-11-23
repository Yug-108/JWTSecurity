package com.example.security.Security.Service;

import java.util.Collections;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.security.Security.Entity.Customer;
import com.example.security.Security.Repo.CusRepo;

@Service
public class CustomerService implements UserDetailsService{

	@Autowired
	private CusRepo repo;
	
	@Override
	public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
		
		Customer cus = repo.findByEmail(email);
		return new User(cus.getEmail(),cus.getPwd(), Collections.emptyList());
	}

}
