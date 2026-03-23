package com.ecommerce.productapi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.ecommerce.productapi.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Integer> {

    // 🔹 Derived Methods
    List<Product> findByCategory(String category);

    List<Product> findByPriceBetween(double min, double max);

    // 🔹 JPQL Queries

    @Query("SELECT p FROM Product p ORDER BY p.price ASC")
    List<Product> getAllSorted();

    @Query("SELECT p FROM Product p WHERE p.price > :price")
    List<Product> getExpensiveProducts(double price);

    @Query("SELECT p FROM Product p WHERE p.category = :category")
    List<Product> getByCategoryJPQL(String category);
}