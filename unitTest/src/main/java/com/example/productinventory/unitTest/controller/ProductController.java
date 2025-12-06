package com.example.productinventory.unitTest.controller;

import com.example.productinventory.unitTest.model.Product;
import com.example.productinventory.unitTest.service.ProductManagerService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductManagerService productManagerService;

    public ProductController(ProductManagerService productManagerService) {
        this.productManagerService = productManagerService;
    }

    @GetMapping("/{sku}")
    public ResponseEntity<Product> getProductBySku(@PathVariable String sku) {
        Product product = productManagerService.findProductBySku(sku);
        return ResponseEntity.ok(product);
    }

    @PostMapping("/{sku}/restock")
    public ResponseEntity<Product> restockProduct(
            @PathVariable String sku,
            @RequestParam int quantity
    ) {
        Product product = productManagerService.restockProduct(sku, quantity);
        return ResponseEntity.ok(product);
    }
}