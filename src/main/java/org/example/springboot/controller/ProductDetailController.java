package org.example.springboot.controller;

import lombok.RequiredArgsConstructor;
import org.example.springboot.dto.request.ProductDetailCreateRequest;
import org.example.springboot.entity.ProductDetail;
import org.example.springboot.service.ProductDetailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class ProductDetailController {
    private final ProductDetailService productDetailService;

    @GetMapping("/getListProductDetail")
    public ResponseEntity<List<ProductDetail>> getAll(){
        return ResponseEntity.ok(productDetailService.getAll());
    }

    @PostMapping("/createDetail")
    public ResponseEntity<ProductDetail> createDetail(@RequestBody ProductDetailCreateRequest request){
        return ResponseEntity.ok(productDetailService.create(request));
    }
}
