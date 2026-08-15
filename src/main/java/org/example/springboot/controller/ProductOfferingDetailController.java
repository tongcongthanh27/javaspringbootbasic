package org.example.springboot.controller;

import lombok.RequiredArgsConstructor;
import org.example.springboot.dto.request.AssignProductDetailRequest;
import org.example.springboot.entity.ProductOfferings;
import org.example.springboot.service.ProductOfferingDetailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class ProductOfferingDetailController {
    private final ProductOfferingDetailService productOfferingDetailService;

    @PostMapping("/assginProductDetail")
    public ResponseEntity<ProductOfferings> assignProductDetail(@RequestBody AssignProductDetailRequest request){
        return ResponseEntity.ok(productOfferingDetailService.create(request));
    }

}
