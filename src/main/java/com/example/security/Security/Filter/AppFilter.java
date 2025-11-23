package com.example.security.Security.Filter;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.example.security.Security.Service.CustomerService;
import com.example.security.Security.Service.JWTService;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class AppFilter extends OncePerRequestFilter{
	
	@Autowired
	private JWTService jwt;
	
	@Autowired
	private CustomerService ser;

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		
		String token = null; 
		
		String username = null;
		
		String header = request.getHeader("Authorization");
		if(header!=null && header.startsWith("Bearer ")) {
			token = header.substring(7);
			username = jwt.extractUsername(token);
		}
		
		if(username!=null && SecurityContextHolder.getContext().getAuthentication() ==null) {
			UserDetails user = ser.loadUserByUsername(username);
			boolean isValid = jwt.validateToken(token, user);
			
			if(isValid) {
				UsernamePasswordAuthenticationToken auth = new UsernamePasswordAuthenticationToken(user,null,user.getAuthorities());
				auth.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
				SecurityContextHolder.getContext().setAuthentication(auth);
			}
		}
		
		filterChain.doFilter(request, response);
		
	}
	
}
