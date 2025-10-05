package com.learning.spring_security.event;

import org.springframework.context.ApplicationEvent;

public class ProductCreatedEvent extends ApplicationEvent {
    private final String productName;

    public ProductCreatedEvent(Object source, String productName) {
        super(source);
        this.productName = productName;
    }

    public String getProductName() {
        return productName;
    }
}