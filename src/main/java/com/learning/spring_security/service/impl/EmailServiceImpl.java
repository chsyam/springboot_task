package com.learning.spring_security.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

import com.learning.spring_security.event.ProductCreatedEvent;
import com.learning.spring_security.event.UserCreatedEvent;
import com.learning.spring_security.service.EmailService;
import com.learning.spring_security.service.ProductService;

@Service
public class EmailServiceImpl implements EmailService {

	@Autowired
	private ProductService productService;

	@Override
	public void sendUserCreatedEmail(String username) {
		productService.fetchAllProducts();
		System.out.println("\n******************************\nSending welcome email to user: " + username
				+ " & including some product recommendations in email.\n");
	}

	@Override
	public void sendProductCreatedEmail(String productName) {
		System.out.println("\n******************************\nSending product creation alert email to user for product: "
				+ productName + "\n");
	}

	@EventListener
	public void onUserCreated(UserCreatedEvent event) {
		sendUserCreatedEmail(event.getUsername());
	}

	@EventListener
	public void onProductCreated(ProductCreatedEvent event) {
		sendProductCreatedEmail(event.getProductName());
	}
}