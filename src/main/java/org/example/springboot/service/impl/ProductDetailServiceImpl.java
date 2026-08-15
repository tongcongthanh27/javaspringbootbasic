package org.example.springboot.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.springboot.dto.request.ProductDetailCreateRequest;
import org.example.springboot.entity.ProductDetail;
import org.example.springboot.repository.ProductDetailRepo;
import org.example.springboot.service.ProductDetailService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductDetailServiceImpl implements ProductDetailService {
    private final ProductDetailRepo productDetailRepo;

    @Override
    public List<ProductDetail> getAll() {
        return productDetailRepo.findAll();
    }

    @Override
    @Transactional
    public ProductDetail create(ProductDetailCreateRequest request) {
        ProductDetail productDetail = new ProductDetail();
        productDetail.setBrand(request.getBrand());
        productDetail.setPower(request.getPower());
        productDetail.setImage(request.getImage());
        productDetail.setFeature(request.getFeature());
        productDetail.setWeight(request.getWeight());
        productDetail.setVideo(request.getVideo());
        return productDetailRepo.save(productDetail);
    }
}
