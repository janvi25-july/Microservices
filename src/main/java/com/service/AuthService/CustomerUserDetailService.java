package com.service.AuthService;

import java.util.Collections;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.service.Repository.UserRepository;
import com.service.entity.User;

@Service
public class CustomerUserDetailService implements UserDetailsService {
	@Autowired
	private UserRepository userRepository;
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException{
		
User user1 =userRepository.findByUsername(username);
return new org.springframework.security.core.userdetails.User(user1.getUsername(),user1.getPassword(),Collections.singleton(new SimpleGrantedAuthority(user1.getRole())));


	}
}
