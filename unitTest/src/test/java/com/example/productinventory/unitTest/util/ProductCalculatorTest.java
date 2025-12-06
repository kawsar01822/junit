package com.example.productinventory.unitTest.util;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProductCalculatorTest {

    private final ProductCalculator calculator = new ProductCalculator();

    @Test
    void calculateDiscountedPrice_zeroPercentDiscount() {
        double result = calculator.calculateDiscountedPrice(100.0, 0.0);
        assertEquals(100.0, result, 0.0001);
    }

    @Test
    void calculateDiscountedPrice_fiftyPercentDiscount() {
        double result = calculator.calculateDiscountedPrice(200.0, 0.5);
        assertEquals(100.0, result, 0.0001);
    }

    @Test
    void calculateDiscountedPrice_fullDiscount() {
        double result = calculator.calculateDiscountedPrice(150.0, 1.0);
        assertEquals(0.0, result, 0.0001);
    }

    @Test
    void calculateDiscountedPrice_invalidDiscountRate_throwsException() {
        assertThrows(IllegalArgumentException.class,
                () -> calculator.calculateDiscountedPrice(100.0, 1.5));
    }

    @Test
    void isQuantitySufficient_whenSufficient() {
        assertTrue(calculator.isQuantitySufficient(10, 5));
        assertTrue(calculator.isQuantitySufficient(5, 5));
    }

    @Test
    void isQuantitySufficient_whenInsufficient() {
        assertFalse(calculator.isQuantitySufficient(3, 5));
    }
}