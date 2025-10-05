package com.learning.spring_security.service.impl;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import com.learning.spring_security.entity.Product;
import com.learning.spring_security.event.ProductCreatedEvent;
import com.learning.spring_security.exception.ProductNotFoundException;
import com.learning.spring_security.repository.ProductRepository;
import com.learning.spring_security.service.ProductService;

@Service
@Primary
public class ProductServiceImpl implements ProductService {

	private Map<Integer, AtomicInteger> productStock = new ConcurrentHashMap<>();

	public ProductServiceImpl() {
		productStock.put(1, new AtomicInteger(10));
	}

	@Autowired
	private ProductRepository productRepository;

	@Autowired
	private ApplicationEventPublisher publisher;

	boolean flag;

	@Override
	public Product saveProduct(Product product) {
		Product saved = productRepository.save(product);
		
		publisher.publishEvent(new ProductCreatedEvent(this, saved.getName()));
		return saved;
	}

	@Override
	public List<Product> fetchAllProducts() {
		return productRepository.findAll();
	}

	@Override
	public Product fetchProduct(Long id) throws ProductNotFoundException {
		Product product = null;
		if (id != null && id != 0) {
			flag = productRepository.existsById(id);
		}
		if (flag)
			product = productRepository.findById(id).get();
		else
			throw new ProductNotFoundException("Product Not Found");
		return product;
	}

	@Override
	public boolean purchaseProduct(int productId) {
		AtomicInteger stock = productStock.get(productId);
		if (stock != null && stock.get() > 0) {
			stock.decrementAndGet();
			return true;
		}
		return false;
	}

	@Override
	public int getStock(int productId) {
		return productStock.get(productId).get();
	}

}