package com.flm.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.flm.dao.UserRepository;
import com.flm.models.User;

@Service
public class UserService {

	@Autowired
	private UserRepository userRepository;
	private User user;

	public String save() {
		User user = new User(101, "Nanditha", 25);
		User savedUser = userRepository.save(user);
		return savedUser.getUserName();

	}

	public void getUser() {
		Optional<User> userInfo = userRepository.findById(1);
		User user = userInfo.get(); // get is from optional,it is used to fetch the data
		System.out.println(user);
	}
	
	public void getAllUsers() {
		List<User> allUsers = userRepository.findAll();
		System.out.println(allUsers);
	}
	
	public void getUserByName() {
		User user2 = userRepository.findByName("Nanditha");
		System.out.println(user2);
	}
	
	public void getUserByAge() {
		User user = userRepository.findByUserAge(25);
		System.out.println(user);
	}
	
	public void findByName() {
		User user = userRepository.findByUserName("Nanditha");
		System.out.println(user);
	}
	
	public User findByUserNameAndAge(String name, int age) {
		User user = userRepository.findByUserNameAndAge(name, age);
		return user;
	}
	
	public User findByUserNameOrAge(String name, int age) {
		User user = userRepository.findByUserNameOrAge(name, age);
		return user;
	}
	
	public List<User> findByUserNameStartingWith(String name) {
		 List<User> users = userRepository.findByUserNameStartingWith(name);
		return users;
	}
	
	
	

}
