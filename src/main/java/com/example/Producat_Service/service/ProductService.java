package com.example.Producat_Service.service;

import com.example.Producat_Service.entity.Product;
import com.example.Producat_Service.repository.ProductRepo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
public class ProductService {

    @Autowired
    ProductRepo productRepo;

    // ADD PRODUCT
    public Product addProduct(Product product) {

        log.info("Adding new product: {}", product.getProductName());
        log.debug("Product details: {}", product);

        Product savedProduct = productRepo.save(product);

        log.info("Product saved successfully with id: {}", savedProduct.getProductId());

        return savedProduct;
    }

    // GET ALL PRODUCTS
    public List<Product> getAllProducts() {

        log.info("Fetching all products from database");

        List<Product> products = productRepo.findAll();

        log.info("Total products fetched: {}", products.size());

        return products;
    }

    // GET PRODUCT BY ID (optional but recommended)
    public Product getProductById(Long id) {

        log.info("Fetching product by id: {}", id);

        Product product = productRepo.findById(id)
                .orElseThrow(() -> {
                    log.error("Product not found with id: {}", id);
                    return new RuntimeException("Product not found with id: " + id);
                });

        log.info("Product fetched successfully: {}", product.getProductName());

        return product;
    }
}