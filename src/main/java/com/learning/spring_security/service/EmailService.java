package com.learning.spring_security.service;

public interface EmailService {
	void sendUserCreatedEmail(String username);

	void sendProductCreatedEmail(String productName);
}