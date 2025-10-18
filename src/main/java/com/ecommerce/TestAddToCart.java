package com.ecommerce;

import com.ecommerce.service.CartService;

/**
 * Simple CLI test runner to reproduce add-to-cart behavior without the GUI.
 * Usage: java com.ecommerce.TestAddToCart [userId] [productId] [quantity]
 */
public class TestAddToCart {
    public static void main(String[] args) {
        int userId = 1;
        int productId = 1;
        int quantity = 1;

        try {
            if (args.length >= 1) userId = Integer.parseInt(args[0]);
            if (args.length >= 2) productId = Integer.parseInt(args[1]);
            if (args.length >= 3) quantity = Integer.parseInt(args[2]);
        } catch (NumberFormatException nfe) {
            System.err.println("Invalid numeric argument, using defaults 1 1 1");
        }

        System.out.println("TestAddToCart: userId=" + userId + " productId=" + productId + " quantity=" + quantity);

        CartService cartService = new CartService();
        try {
            boolean success = cartService.addProduct(userId, productId, quantity);
            System.out.println("CartService.addProduct returned: " + success);
        } catch (Exception e) {
            System.err.println("Exception calling CartService.addProduct: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
