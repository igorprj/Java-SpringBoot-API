package com.example.demo.Repository;

import com.example.demo.model.Product;
import jakarta.persistence.Id;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface Repositories extends JpaRepository<Product, Long> {

    boolean existsByName(String name);
}
