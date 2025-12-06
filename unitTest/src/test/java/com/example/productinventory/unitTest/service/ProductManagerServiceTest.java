package com.example.productinventory.unitTest.service;

import com.example.productinventory.unitTest.exception.ProductNotFoundException;
import com.example.productinventory.unitTest.model.Product;
import com.example.productinventory.unitTest.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductManagerServiceTest {

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProductManagerService productManagerService;

    @Test
    void findProductBySku_successfulFind() {
        // Arrange
        Product p = new Product(1L, "SKU-123", "Test Product", 10, 50.0);
        when(productRepository.findBySku("SKU-123")).thenReturn(Optional.of(p));

        // Act
        Product result = productManagerService.findProductBySku("SKU-123");

        // Assert
        assertNotNull(result);
        assertEquals("SKU-123", result.getSku());
        assertEquals("Test Product", result.getName());
        verify(productRepository, times(1)).findBySku("SKU-123");
    }

    @Test
    void findProductBySku_productNotFound_throwsException() {
        // Arrange
        when(productRepository.findBySku("MISSING")).thenReturn(Optional.empty());

        // Act + Assert
        assertThrows(ProductNotFoundException.class,
                () -> productManagerService.findProductBySku("MISSING"));
        verify(productRepository, times(1)).findBySku("MISSING");
    }

    @Test
    void restockProduct_successfulRestock() {
        // Arrange
        Product existing = new Product(1L, "SKU-123", "Test Product", 10, 50.0);
        when(productRepository.findBySku("SKU-123")).thenReturn(Optional.of(existing));
        when(productRepository.save(any(Product.class))).thenAnswer(invocation -> invocation.getArgument(0));

        // Act
        Product updated = productManagerService.restockProduct("SKU-123", 5);

        // Assert
        assertEquals(15, updated.getQuantity());
        verify(productRepository, times(1)).findBySku("SKU-123");
        verify(productRepository, times(1)).save(existing);
    }

    @Test
    void restockProduct_productNotFound_throwsException() {
        // Arrange
        when(productRepository.findBySku("MISSING")).thenReturn(Optional.empty());

        // Act + Assert
        assertThrows(ProductNotFoundException.class,
                () -> productManagerService.restockProduct("MISSING", 5));

        verify(productRepository, times(1)).findBySku("MISSING");
        verify(productRepository, never()).save(any());
    }
}