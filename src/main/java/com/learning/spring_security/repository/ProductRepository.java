package com.learning.spring_security.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.learning.spring_security.entity.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

}
