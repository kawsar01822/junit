package com.example.productinventory.unitTest.service;

import com.example.productinventory.unitTest.exception.ProductNotFoundException;
import com.example.productinventory.unitTest.model.Product;
import com.example.productinventory.unitTest.repository.ProductRepository;
import org.springframework.stereotype.Service;

@Service
public class ProductManagerService {

    private final ProductRepository productRepository;

    public ProductManagerService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    /**
     * Retrieve a product by SKU or throw ProductNotFoundException.
     */
    public Product findProductBySku(String sku) {
        return productRepository.findBySku(sku)
                .orElseThrow(() -> new ProductNotFoundException(sku));
    }

    /**
     * Restock (increase quantity) for a product and save.
     * Throws ProductNotFoundException if product does not exist.
     */
    public Product restockProduct(String sku, int quantityToAdd) {
        Product product = productRepository.findBySku(sku)
                .orElseThrow(() -> new ProductNotFoundException(sku));

        product.setQuantity(product.getQuantity() + quantityToAdd);
        return productRepository.save(product);
    }
}
