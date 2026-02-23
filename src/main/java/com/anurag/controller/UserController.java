package com.anurag.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

import com.anurag.entity.User;
import com.anurag.service.BookService;
import com.anurag.service.UserService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;



@RestController
@RequestMapping("/user")
public class UserController {
	
	@Autowired
	UserService userservice;
	
	@GetMapping("/")
	public String home() {
		return "Welcome to Book Web Service";
	}
	
	@PostMapping("/saveUser")
	public boolean SaveUser(@RequestBody User user) {																				
		return userservice.saveUser(user);
	}
	
	@PostMapping("/checkLogin")
	public User CheckLogin(@RequestParam String email , @RequestParam String password) {
		return userservice.checkLogin(email, password);
	}
	
	
}
