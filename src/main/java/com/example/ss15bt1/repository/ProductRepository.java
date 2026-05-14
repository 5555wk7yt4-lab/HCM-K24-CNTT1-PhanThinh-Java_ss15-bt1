package com.example.ss15bt1.repository;

import com.example.ss15bt1.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    
    /**
     * Tìm kiếm sản phẩm theo danh mục, giá <= maxPrice và còn hàng trong kho
     * 
     * @param category Danh mục sản phẩm
     * @param maxPrice Giá tối đa
     * @param minStock Số lượng tồn kho tối thiểu (truyền 0 để lọc stockQuantity > 0)
     * @return Danh sách sản phẩm thỏa mãn điều kiện
     */
    List<Product> findByCategoryAndPriceLessThanEqualAndStockQuantityGreaterThan(
            String category, 
            Double maxPrice,
            Integer minStock
    );
}
