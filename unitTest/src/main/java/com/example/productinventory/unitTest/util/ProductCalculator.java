package com.example.productinventory.unitTest.util;

/**
 * Utility class for simple product-related calculations.
 */
public class ProductCalculator {

    /**
     * Calculates the final price after applying a percentage discount.
     *
     * @param originalPrice original price (must be >= 0)
     * @param discountRate  discount rate between 0.0 and 1.0 (e.g. 0.2 = 20%)
     * @return discounted price
     * @throws IllegalArgumentException if arguments are invalid
     */
    public double calculateDiscountedPrice(double originalPrice, double discountRate) {
        if (originalPrice < 0) {
            throw new IllegalArgumentException("Original price cannot be negative");
        }
        if (discountRate < 0 || discountRate > 1) {
            throw new IllegalArgumentException("Discount rate must be between 0 and 1");
        }
        return originalPrice * (1 - discountRate);
    }

    /**
     * Checks if the current quantity is sufficient for the required quantity.
     */
    public boolean isQuantitySufficient(int currentQuantity, int requiredQuantity) {
        return currentQuantity >= requiredQuantity;
    }
}