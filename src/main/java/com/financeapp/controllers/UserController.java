package com.financeapp.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.financeapp.dtos.ApiResponse;
import com.financeapp.dtos.AuthRequest;
import com.financeapp.dtos.AuthResponse;
import com.financeapp.dtos.UpdateRoleRequest;
import com.financeapp.dtos.UserRequest;
import com.financeapp.entities.Role;
import com.financeapp.entities.User;
import com.financeapp.repositories.UserRepository;
import com.financeapp.security.JwtUtil;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;

import jakarta.validation.Valid;

@RestController
public class UserController {
	
	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private JwtUtil jwtUtil;
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	@Autowired
	AuthenticationManager authenticationManager;
	
	@PostMapping("/auth/register")
	public ResponseEntity<?> register(@Valid @RequestBody UserRequest request) {

	    User user = new User();

	    user.setName(request.getName());
	    user.setEmail(request.getEmail());
	    user.setPassword(passwordEncoder.encode(request.getPassword()));

	    
	    user.setRole(Role.VIEWER);

	    // default
	    user.setActive(true);

	    userRepository.save(user);

	    return ResponseEntity.ok(ApiResponse.success("User registered successfully"));
	}
	
	@PostMapping("/auth/login")
	public ResponseEntity<?> login(@RequestBody AuthRequest request) {

	    authenticationManager.authenticate(
	        new UsernamePasswordAuthenticationToken(
	            request.getEmail(),
	            request.getPassword()
	        )
	    );

	    String token = jwtUtil.generateToken(request.getEmail());

	    return ResponseEntity.ok(
	    	    ApiResponse.success("Login successful", new AuthResponse(token))
	    	);
	}
	
	

	@PutMapping("/admin/users/{id}/role")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<?> updateUserRole(
	        @PathVariable Long id,
	        @RequestBody UpdateRoleRequest request) {

	    User user = userRepository.findById(id)
	            .orElseThrow(() -> new RuntimeException("User not found"));

	   
	    if (request.getRole() == Role.ADMIN) {
	        throw new RuntimeException("Cannot assign ADMIN role");
	    }

	    user.setRole(request.getRole());

	    userRepository.save(user);

	    return ResponseEntity.ok(ApiResponse.success("User role updated successfully"));
	}
	
}
