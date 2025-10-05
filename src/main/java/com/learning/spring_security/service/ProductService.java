package com.learning.spring_security.service;

import java.util.List;

import com.learning.spring_security.entity.Product;
import com.learning.spring_security.exception.ProductNotFoundException;

public interface ProductService {
	public Product saveProduct(Product product);

	public List<Product> fetchAllProducts();

	public Product fetchProduct(Long id) throws ProductNotFoundException;

	boolean purchaseProduct(int productId);

	int getStock(int productId);

}