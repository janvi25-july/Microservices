package com.service.controller;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.service.AuthService.AuthService;
import com.service.Repository.UserRepository;
import com.service.dto.APIResponse;
import com.service.dto.LoginDto;
import com.service.dto.UserDto;
import com.service.entity.User;
import com.service.jwt.JWTService;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {
	 private final UserRepository userRepository;
	 

@Autowired
private AuthService authService;
@Autowired
private AuthenticationManager authManager;
@Autowired
private JWTService jwtService ;

AuthController(UserRepository userRepository) {
    this.userRepository = userRepository;
}

	@PostMapping("/register")  // save the data
public ResponseEntity<APIResponse<String>>register
(@RequestBody UserDto dto){
	
	APIResponse<String> response= authService.register(dto);
return new ResponseEntity<>(response,HttpStatusCode.valueOf(response.getStatus()));	

}
	@PostMapping("/login")
public ResponseEntity<APIResponse<String>>loginCheck(@RequestBody LoginDto loginDto){
APIResponse<String> response= new APIResponse<>();

UsernamePasswordAuthenticationToken token =new UsernamePasswordAuthenticationToken(loginDto.getUsername(),loginDto.getPassword());
try {
	Authentication authenticates=authManager.authenticate(token);
	
	if (authenticates.isAuthenticated()){
		 String jwtToken = jwtService.generateToken(loginDto.getUsername(),
	                authenticates.getAuthorities().iterator().next().getAuthority());
		 System.out.println("Generated Token: " + jwtToken);
		 
 
		response.setMessage("Login Succesful");
		response.setStatus(200);
		response.setData(jwtToken);
		return new ResponseEntity<>(response,HttpStatusCode.valueOf(response.getStatus()));
	}
	
} catch (Exception e) {
	// TODO: handle exception
}
response.setMessage("Failed");
response.setStatus(401);
response.setData("Un-Authorized Acess");
return new ResponseEntity<>(response,HttpStatusCode.valueOf(response.getStatus()));


}
	 
	 @GetMapping("/get-user")
	 public User getUser(@RequestParam String username) {
		 
		 return userRepository.findByUsername(username);
	 }
}