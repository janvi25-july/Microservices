package com.service.AuthService;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.Repository;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.service.Repository.UserRepository;
import com.service.dto.APIResponse;
import com.service.dto.UserDto;
import com.service.entity.User;


@Service
public class AuthService {
	@Autowired
private	UserRepository userRepository;
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	public APIResponse<String>register(UserDto dto){

	if (userRepository.existsByUsername(dto.getUsername())) {
	
	APIResponse<String> response=new APIResponse<>();
	response.setMessage("Registration Failed");
	response.setStatus(500);
	response.setData("user with username exists");
	   return response;
	}

	if (userRepository.existsByEmail(dto.getEmail())) {
	
	APIResponse<String> response=new APIResponse<>();
	response.setMessage("Registration Failed");
	response.setStatus(500);
	response.setData("user with Email exists");
	   return response;
	}
	User user=new User();
	BeanUtils.copyProperties(dto, user);
	user.setPassword(passwordEncoder.encode(dto.getPassword()));
	userRepository.save(user);
	
	APIResponse<String> response=new APIResponse<>();
	response.setMessage("Registration Done");
	response.setStatus(201);
	response.setData("user is registered");
	   return response;
	
}
}
