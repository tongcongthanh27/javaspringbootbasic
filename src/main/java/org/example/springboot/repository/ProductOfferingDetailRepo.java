package org.example.springboot.repository;

import org.example.springboot.entity.ProductOfferingDetail;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductOfferingDetailRepo extends JpaRepository<ProductOfferingDetail, Long> {
}
