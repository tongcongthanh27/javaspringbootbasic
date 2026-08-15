package org.example.springboot.service;

import org.example.springboot.dto.request.ProductOfferingCreateResquest;
import org.example.springboot.entity.ProductOfferings;
import org.springframework.data.domain.Page;

import java.util.List;

public interface ProductOfferingService {
    ProductOfferings getById(Long id);

    Page<ProductOfferings> getAll(Integer pageSize, Integer pageNumber);

    List<ProductOfferings> getByName(String name);

    List<ProductOfferings> getByNameAndPrice(String name, Long price);

    ProductOfferings createProducts(ProductOfferingCreateResquest resquest);

    ProductOfferings updateProduct(ProductOfferings productOfferings, Long id);

    List<ProductOfferings> filter(String name, Long minPrice, Long maxPrice, String color, String status);
}
