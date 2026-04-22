package com.example.Producat_Service.controller;

import com.example.Producat_Service.entity.Product;
import com.example.Producat_Service.repository.ProductRepo;
import com.example.Producat_Service.service.ProductService;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/product")
public class ProductController {
    private static final Logger log = LoggerFactory.getLogger(ProductController.class);

    @Autowired
    ProductService productService;

    @Autowired
    ProductRepo productRepo;

    // ADD PRODUCT
    @PostMapping("/")
    public Product addProduct(@RequestBody Product product) {

        log.info("Received request to add product: {}", product.getProductName());
        log.debug("Product payload: {}", product);

        Product savedProduct = productService.addProduct(product);

        log.info("Product created successfully with id: {}", savedProduct.getProductId());

        return savedProduct;
    }

    // GET PRODUCT BY ID
    @GetMapping("/{id}")
    public Product getProduct(@PathVariable Long id) {

        log.info("Fetching product with id: {}", id);

        Product product = productRepo.findById(id)
                .orElseThrow(() -> {
                    log.error("Product not found with id: {}", id);
                    return new RuntimeException("Product not found with id: " + id);
                });

        log.info("Product found: {}", product.getProductName());

        return product;
    }

    // GET ALL PRODUCTS
    @GetMapping
    public List<Product> getAll() {

        log.info("Fetching all products");

        List<Product> products = productRepo.findAll();

        log.info("Total products found: {}", products.size());

        return products;
    }
}