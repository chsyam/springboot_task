package com.learning.spring_security.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.learning.spring_security.entity.UserInfo;
import com.learning.spring_security.event.UserCreatedEvent;
import com.learning.spring_security.repository.UserInfoRepository;
import com.learning.spring_security.service.UserInfoService;

@Service
public class UserInfoServiceImpl implements UserInfoService {
	@Autowired
	private UserInfoRepository userInfoRepository;

	@Autowired
	private ApplicationEventPublisher publisher;
	
	@Autowired
	private PasswordEncoder passwordEncoder;

	boolean flag;

	@Override
	public String addUser(UserInfo userInfo) {

		List<UserInfo> userList = userInfoRepository.findAll();

		if (null != userList) {
			for (UserInfo user : userList) {
				if (user.getUsername().equals(userInfo.getUsername()))
					flag = true;
				else
					flag = false;
			}
		}
		if (flag) {
			return "User already exists";
		} else {
			userInfo.setPassword(passwordEncoder.encode(userInfo.getPassword()));
			userInfoRepository.save(userInfo);

			publisher.publishEvent(new UserCreatedEvent(this, userInfo.getUsername()));
			return "User saved and email sent!";
		}
	}
}