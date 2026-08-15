package org.example.springboot.repository;

import org.example.springboot.entity.ProductDetail;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductDetailRepo extends JpaRepository<ProductDetail, Long> {
}
