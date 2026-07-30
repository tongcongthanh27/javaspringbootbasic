package org.example.springboot.service;

import org.example.springboot.entity.ProductOfferings;

import java.util.List;

public interface ProductOfferingService {
    ProductOfferings getById(Long id);

    List<ProductOfferings> getAll();

    List<ProductOfferings> getByName(String name);

    List<ProductOfferings> getByNameAndPrice(String name, Long price);

    ProductOfferings createProducts(ProductOfferings productOfferings);

    ProductOfferings updateProduct(ProductOfferings productOfferings, Long id);
}
