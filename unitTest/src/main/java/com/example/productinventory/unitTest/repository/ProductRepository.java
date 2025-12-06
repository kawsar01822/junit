package com.example.productinventory.unitTest.repository;

import com.example.productinventory.unitTest.model.Product;

import java.util.Optional;

public interface ProductRepository {

    Optional<Product> findBySku(String sku);

    Product save(Product product);
}
