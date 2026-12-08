package com.ecommerce;

import java.util.ArrayList;
import java.util.List;

public class ShoppingCart {
    private List<CartItem> items = new ArrayList<>();

    public void addItem(Product product, int quantity) {
        if (product.getStock() < quantity) {
            System.out.println("Insufficient stock for: " + product.getName());
            return;
        }
        items.add(new CartItem(product, quantity));
        System.out.println("Added to cart: " + product.getName() + " (Qty: " + quantity + ")");
    }

    public void viewCart() {
        if (items.isEmpty()) {
            System.out.println("Your cart is empty.");
            return;
        }
        System.out.println("\n--- Shopping Cart ---");
        for (CartItem item : items) {
            System.out.println(item);
        }
        System.out.println("Total Amount: Rs." + getTotalAmount());
    }

    public double getTotalAmount() {
        double total = 0;
        for (CartItem item : items) {
            total += item.getItemTotal();
        }
        return total;
    }

    public List<CartItem> getItems() {
        return items;
    }

    public void clearCart() {
        items.clear();
    }
}