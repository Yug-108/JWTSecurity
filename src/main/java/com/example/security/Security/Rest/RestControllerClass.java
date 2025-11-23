package com.example.security.Security.Rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.security.Security.Entity.Customer;
import com.example.security.Security.Repo.CusRepo;
import com.example.security.Security.Service.CustomerService;
import com.example.security.Security.Service.JWTService;

@RestController
public class RestControllerClass {

	@Autowired
	private CusRepo repo;
	@Autowired
	private PasswordEncoder encode;
	
	@Autowired
	private AuthenticationManager auth;
	
	@Autowired
	private JWTService jwt;
	
	@Autowired
	private CustomerService customerService;
	
	@GetMapping("/welcome")
	public String welcome() {
		return "Welocme bro";
	}
	
	@PostMapping("/register")
	public ResponseEntity<Customer> register(@RequestBody Customer cus){
		System.out.println(cus);
		String password = encode.encode(cus.getPwd());
		cus.setPwd(password);
		Customer c1 = repo.save(cus);
		return new ResponseEntity<>(c1, HttpStatus.CREATED);
		
	}
	
	@PostMapping("/login")
	public ResponseEntity<String> auth(@RequestBody Customer cus) throws Exception{
		System.out.println(cus);
		UsernamePasswordAuthenticationToken token=new UsernamePasswordAuthenticationToken(cus.getEmail(),cus.getPwd());
		
		try {
			if(auth.authenticate(token).isAuthenticated()) {
				return new ResponseEntity<>(jwt.generateToken(customerService.loadUserByUsername(cus.getEmail())), HttpStatus.OK);
			}
		}catch(Exception e){
			e.printStackTrace();
		}
		
		
		return new ResponseEntity<>("Invalid Credentials", HttpStatus.BAD_REQUEST);
	}
}
