package com.flm.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.flm.models.User;
import com.flm.services.UserPageService;
import com.flm.services.UserService;

@RestController
public class UserController {

	@Autowired
	private UserService userService;

	@Autowired
	private UserPageService userPageService;

	@GetMapping("/saveUser")
	public String saveUser() {
		String username = userService.save();
		return username;

	}

	@GetMapping("/user")
	public void findUser() {
		userService.getUser();
	}

	@GetMapping("/all-user")
	public void findAllUser() {
		userService.getAllUsers();
	}

	@GetMapping("/user-byname")
	public void findUserByName() {
		userService.getUserByName();
	}

	@GetMapping("user-byAge")
	public void findUserByAge() {
		userService.getUserByAge();
	}

	@GetMapping("/findByName")
	public void findByName() {
		userService.findByName();

	}

	@GetMapping("/byNameAndAge")
	public User findByUserNameAndAge(@RequestParam(name = "name") String name, @RequestParam(name = "age") int age) {
		User user = userService.findByUserNameAndAge(name, age);
		return user;
	}

	@GetMapping("/byNameOrAge")
	public User findByUserNameOrAge(@RequestParam(name = "name") String name, @RequestParam(name = "age") int age) {
		User user = userService.findByUserNameOrAge(name, age);
		return user;
	}

	@GetMapping("/byNameStartingWith")
	public List<User> findByUerNameStartingWith(@RequestParam(name = "name") String name) {
		List<User> users = userService.findByUserNameStartingWith(name);
		return users;
	}

	@GetMapping("/byPage")
	public Page<User> getUsersByPage(@RequestParam(name = "page") int page, @RequestParam(name = "size") int size) {
		return userPageService.getUserByPage(page, size);

	}
	
	@GetMapping("/byPageSorted")
	public Page<User> getUsersByPageAndSort(@RequestParam(name = "page") int page, @RequestParam(name = "size") int size) {
		return userPageService.getUserByPageAndSort(page, size);

	}

}
