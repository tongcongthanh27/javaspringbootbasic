package org.example.springboot.controller;

import org.example.springboot.entity.ProductOfferings;
import org.example.springboot.service.ProductOfferingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProductOfferingController {

    @Autowired
    private ProductOfferingService productOfferingService;

    @GetMapping("/product")
    public ResponseEntity<ProductOfferings> getById( Long id){
        return ResponseEntity.ok(productOfferingService.getById(1L));
    }
    
    @GetMapping("/products")
    public ResponseEntity<List<ProductOfferings>> getAll(){
        return ResponseEntity.ok(productOfferingService.getAll());
    }

    @GetMapping("/productsByName")
    public ResponseEntity<List<ProductOfferings>> getByName(String name){
        name = "Product_1";
        return ResponseEntity.ok(productOfferingService.getByName(name));
    }

    @GetMapping("/productsByNameAndPrice")
    public ResponseEntity<List<ProductOfferings>> getByNameAndPrice(String name, Long price){
        name = "Product_1";
        price = 1000L;
        return ResponseEntity.ok(productOfferingService.getByNameAndPrice(name, price));
    }

    @PostMapping("/createProduct")
    public ResponseEntity<ProductOfferings> createProduct(@RequestBody ProductOfferings productOfferings){
        return ResponseEntity.ok(productOfferingService.createProducts(productOfferings));
    }

    @PutMapping("/updateProduct/{id}")
    public ResponseEntity<ProductOfferings> updateProduct(@RequestBody ProductOfferings productOfferings, @PathVariable Long id){
        return ResponseEntity.ok(productOfferingService.updateProduct(productOfferings, id));
    }
}
