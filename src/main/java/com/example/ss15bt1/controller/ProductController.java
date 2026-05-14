package com.example.ss15bt1.controller;

import com.example.ss15bt1.entity.Product;
import com.example.ss15bt1.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {
    
    private final ProductService productService;
    
    /**
     * Lọc sản phẩm theo danh mục và giá tối đa
     * 
     * @param category Danh mục sản phẩm
     * @param maxPrice Giá tối đa
     * @return Danh sách sản phẩm còn hàng, thuộc danh mục và có giá <= maxPrice
     */
    @GetMapping("/filter")
    public ResponseEntity<List<Product>> filterProducts(
            @RequestParam String category,
            @RequestParam Double maxPrice) {
        List<Product> products = productService.filterProducts(category, maxPrice);
        return ResponseEntity.ok(products);
    }
    
    /**
     * Lấy tất cả sản phẩm
     */
    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts() {
        return ResponseEntity.ok(productService.getAllProducts());
    }
    
    /**
     * Thêm sản phẩm mới
     */
    @PostMapping
    public ResponseEntity<Product> createProduct(@RequestBody Product product) {
        return ResponseEntity.ok(productService.saveProduct(product));
    }
}
