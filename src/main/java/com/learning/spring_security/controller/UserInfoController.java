package com.learning.spring_security.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.learning.spring_security.entity.UserInfo;
import com.learning.spring_security.service.UserInfoService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/users")
public class UserInfoController {

	@Autowired
	private UserInfoService userInfoService;

	@PostMapping("/new")
	public ResponseEntity<String> addNewUser(@Valid @RequestBody UserInfo userInfo) {
		return new ResponseEntity<String>(userInfoService.addUser(userInfo), HttpStatus.CREATED);
	}
}