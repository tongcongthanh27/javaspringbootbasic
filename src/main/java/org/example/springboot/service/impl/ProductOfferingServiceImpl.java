package org.example.springboot.service.impl;

import org.example.springboot.entity.ProductOfferings;
import org.example.springboot.repository.ProductOfferingRepo;
import org.example.springboot.service.ProductOfferingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductOfferingServiceImpl implements ProductOfferingService {

    @Autowired
    private ProductOfferingRepo productOfferingRepo;
    @Override
    public ProductOfferings getById(Long id) {
        Optional<ProductOfferings> product = productOfferingRepo.findById(id);
        if (product.isEmpty()){
            throw new RuntimeException("Khong tim thay product theo id");
        } else {
            return product.get();
        }

    }

    @Override
    public List<ProductOfferings> getAll() {
        return productOfferingRepo.findAll();
    }

    @Override
    public List<ProductOfferings> getByName(String name) {
        return productOfferingRepo.findByName(name);
    }

    @Override
    public List<ProductOfferings> getByNameAndPrice(String name, Long price) {
        return productOfferingRepo.findByNameAndPrice(name, price);
    }

    @Override
    public ProductOfferings createProducts(ProductOfferings productOfferings) {
        return productOfferingRepo.save(productOfferings);
    }

    @Override
    public ProductOfferings updateProduct(ProductOfferings productOfferings, Long id) {
        ProductOfferings productOfferings1 = productOfferingRepo.findById(id).get();

        productOfferings1.setColor(productOfferings.getColor());
        productOfferings1.setName(productOfferings.getName());
        productOfferings1.setPrice(productOfferings.getPrice());
        productOfferings1.setStatus(productOfferings.getStatus());

        return productOfferingRepo.save(productOfferings1);
    }
}
