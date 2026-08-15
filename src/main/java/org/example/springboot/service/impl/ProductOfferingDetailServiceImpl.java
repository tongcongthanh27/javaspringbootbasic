package org.example.springboot.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.springboot.dto.request.AssignProductDetailRequest;
import org.example.springboot.entity.ProductDetail;
import org.example.springboot.entity.ProductOfferingDetail;
import org.example.springboot.entity.ProductOfferings;
import org.example.springboot.repository.ProductDetailRepo;
import org.example.springboot.repository.ProductOfferingDetailRepo;
import org.example.springboot.repository.ProductOfferingRepo;
import org.example.springboot.service.ProductOfferingDetailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductOfferingDetailServiceImpl implements ProductOfferingDetailService {

    private final ProductOfferingRepo productOfferingRepo;
    private final ProductDetailRepo productDetailRepo;
    private final ProductOfferingDetailRepo productOfferingDetailRepo;

    @Override
    @Transactional
    public ProductOfferings create(AssignProductDetailRequest request) {
        ProductOfferings productOfferings = productOfferingRepo.findById(request.getProductOfferingId()).get();
        List<ProductDetail> productDetails = productDetailRepo.findAllById(request.getProductDetailId());
        List<ProductOfferingDetail> productOfferingDetails = new ArrayList<>();
        for (int i = 0 ; i < productDetails.size(); i++){
            ProductOfferingDetail productOfferingDetail = new ProductOfferingDetail();
            productOfferingDetail.setProductOfferings(productOfferings);
            productOfferingDetail.setProductDetail(productDetails.get(i));

            productOfferingDetails.add(productOfferingDetail);
        }
        productOfferingDetailRepo.saveAll(productOfferingDetails);
        productOfferings.setProductOfferingDetail(productOfferingDetails);
        return productOfferings;
    }
}
