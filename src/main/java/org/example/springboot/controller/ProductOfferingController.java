package org.example.springboot.controller;

import lombok.RequiredArgsConstructor;
import org.example.springboot.dto.request.ProductOfferingCreateResquest;
import org.example.springboot.entity.ProductOfferings;
import org.example.springboot.service.ProductOfferingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class ProductOfferingController {


    private final ProductOfferingService productOfferingService;

    @GetMapping("/product")
    public ResponseEntity<ProductOfferings> getById( Long id){
        return ResponseEntity.ok(productOfferingService.getById(1L));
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
    public ResponseEntity<ProductOfferings> createProduct(@RequestBody ProductOfferingCreateResquest resquest){
        return ResponseEntity.ok(productOfferingService.createProducts(resquest));
    }

    @PutMapping("/updateProduct/{id}")
    public ResponseEntity<ProductOfferings> updateProduct(@RequestBody ProductOfferings productOfferings, @PathVariable Long id){
        return ResponseEntity.ok(productOfferingService.updateProduct(productOfferings, id));
    }

    @GetMapping("/filter")
    public ResponseEntity<List<ProductOfferings>> filter(@RequestParam(name = "name", required = false) String name,
                                                         @RequestParam(name = "minPrice", required = false) Long minPrice,
                                                         @RequestParam(name = "maxPrice", required = false) Long maxPrice,
                                                         @RequestParam(name = "color", required = false) String color,
                                                         @RequestParam(name = "status", required = false) String status){
        return ResponseEntity.ok(productOfferingService.filter(name, minPrice, maxPrice, color, status));
    }

    @GetMapping("/products")
    public ResponseEntity<Page<ProductOfferings>> getAll(@RequestParam(name = "page_size") Integer pageSize,
                                                         @RequestParam(name = "page_number") Integer pageNumber){
        return ResponseEntity.ok(productOfferingService.getAll(pageSize, pageNumber));
    }
}
