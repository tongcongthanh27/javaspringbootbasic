package org.example.springboot.service;

import org.example.springboot.dto.request.ProductDetailCreateRequest;
import org.example.springboot.entity.ProductDetail;

import java.util.List;

public interface ProductDetailService {
    List<ProductDetail> getAll();

    ProductDetail create(ProductDetailCreateRequest request);
}
