package com.eslem.Project.services.impl;

import com.eslem.Project.Entities.Product;
import com.eslem.Project.repository.ProductRepository;
import com.eslem.Project.services.ProductRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl {

    private final ProductRepository productRepository;

    // Ürün Ekleme
    public Product createProduct(ProductRequest request) {
        Product product = new Product();
        product.setName(request.getName());
        product.setDescription(request.getDescription());
        product.setUnitPrice(request.getUnitPrice());
        product.setStockAmount(request.getStockAmount());

        return productRepository.save(product);
    }

    // Tüm Ürünleri Listeleme (Dropdown'da göstermek için lazım olacak)
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }
}