package com.dev.inventoryservice.repository;


import com.dev.inventoryservice.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository

public interface ProductRepository extends JpaRepository<Product, Long> {


    boolean existsByName(String name);
}