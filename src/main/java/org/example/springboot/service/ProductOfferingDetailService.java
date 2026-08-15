package org.example.springboot.service;

import org.example.springboot.dto.request.AssignProductDetailRequest;
import org.example.springboot.entity.ProductOfferings;

public interface ProductOfferingDetailService {
    ProductOfferings create(AssignProductDetailRequest request);
}
