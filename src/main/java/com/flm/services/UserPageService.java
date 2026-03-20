package com.flm.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.flm.dao.UserRepository;
import com.flm.models.User;

@Service
public class UserPageService {
	
	@Autowired
	private UserRepository userRepository;
	
	public Page<User> getUserByPage(int pageNumber, int size) {
		PageRequest pageRequest= PageRequest.of(pageNumber, size);
		Page<User> page = userRepository.findAll(pageRequest);
		return page; 
		
	}
	
	public Page<User> getUserByPageAndSort(int pageNumber, int size) {
		Sort ascending = Sort.by("userName").ascending();
		PageRequest pageRequest= PageRequest.of(pageNumber, size, ascending);
		Page<User> page = userRepository.findAll(pageRequest);
		return page; 
		
	}
	
	

}
