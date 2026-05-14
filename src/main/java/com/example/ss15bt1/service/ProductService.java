package com.example.ss15bt1.service;

import com.example.ss15bt1.entity.Product;
import com.example.ss15bt1.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {
    
    private final ProductRepository productRepository;
    
    /**
     * Lọc sản phẩm theo danh mục và giá tối đa, chỉ lấy sản phẩm còn hàng
     * 
     * @param category Danh mục sản phẩm
     * @param maxPrice Giá tối đa
     * @return Danh sách sản phẩm thỏa mãn điều kiện
     */
    public List<Product> filterProducts(String category, Double maxPrice) {
        return productRepository.findByCategoryAndPriceLessThanEqualAndStockQuantityGreaterThan(
                category, 
                maxPrice, 
                0  // Chỉ lấy sản phẩm có stockQuantity > 0
        );
    }
    
    /**
     * Lấy tất cả sản phẩm
     */
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }
    
    /**
     * Thêm sản phẩm mới
     */
    public Product saveProduct(Product product) {
        return productRepository.save(product);
    }
}
