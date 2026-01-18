package com.amazon.amazon_like.catalog.repository;

import com.amazon.amazon_like.catalog.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
