package com.example.productinventory.unitTest.repository;

import com.example.productinventory.unitTest.model.Product;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class InMemoryProductRepository implements ProductRepository {

    private final Map<String, Product> store = new HashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public InMemoryProductRepository() {
        // Seed with one example product to make manual testing easier
        Product p = new Product(idGenerator.getAndIncrement(), "SKU-123", "Example Product", 10, 100.0);
        store.put(p.getSku(), p);
    }

    @Override
    public Optional<Product> findBySku(String sku) {
        return Optional.ofNullable(store.get(sku));
    }

    @Override
    public Product save(Product product) {
        if (product.getId() == null) {
            product.setId(idGenerator.getAndIncrement());
        }
        store.put(product.getSku(), product);
        return product;
    }
}
