package com.popcorn.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.popcorn.dto.LoginRequestDTO;
import com.popcorn.dto.LoginResponseDTO;
import com.popcorn.dto.RegisterRequestDTO;
import com.popcorn.entity.User;
import com.popcorn.service.AuthenticationService;

@RestController
@RequestMapping("/api/user")
public class AuthController {
	
	@Autowired
	private AuthenticationService authenticationService;
	
	@PostMapping("/registernormaluser")
	public ResponseEntity<User> registerNormalUser(@RequestBody RegisterRequestDTO registerRequestDTO){
		
		return ResponseEntity.ok(authenticationService.registerNormalUser(registerRequestDTO));
	}
	
	
	@PostMapping("/login")
	public ResponseEntity<LoginResponseDTO> login(@RequestBody LoginRequestDTO loginRequestDTO){
		
		return ResponseEntity.ok(authenticationService.login(loginRequestDTO));
	}
}
