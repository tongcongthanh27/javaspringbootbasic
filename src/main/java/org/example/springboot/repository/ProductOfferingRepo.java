package org.example.springboot.repository;

import org.example.springboot.entity.ProductOfferings;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductOfferingRepo extends JpaRepository<ProductOfferings, Long> {
    List<ProductOfferings> findByName(String name);

    List<ProductOfferings> findByNameAndPrice(String name, Long price);
}
