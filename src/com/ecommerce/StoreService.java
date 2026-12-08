package com.ecommerce;

import java.util.ArrayList;
import java.util.List;

public class StoreService {
    private List<Product> products = new ArrayList<>();
    private List<Order> orders = new ArrayList<>();

    public StoreService() {
        products.add(new Product(1, "Wireless Mouse", 599.0, 15));
        products.add(new Product(2, "Mechanical Keyboard", 2499.0, 8));
        products.add(new Product(3, "USB-C Hub", 1199.0, 12));
        products.add(new Product(4, "Laptop Stand", 899.0, 10));
    }

    public void showProducts() {
        System.out.println("\n--- Available Products ---");
        for (Product p : products) {
            System.out.println(p);
        }
    }

    public Product findProductById(int id) {
        for (Product p : products) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    public void placeOrder(String customerName, ShoppingCart cart) {
        if (cart.getItems().isEmpty()) {
            System.out.println("Cannot place order. Cart is empty!");
            return;
        }

        for (CartItem item : cart.getItems()) {
            Product p = item.getProduct();
            if (p.getStock() < item.getQuantity()) {
                System.out.println("Stock changed! Not enough stock for " + p.getName());
                return;
            }
        }

        for (CartItem item : cart.getItems()) {
            Product p = item.getProduct();
            p.setStock(p.getStock() - item.getQuantity());
        }

        Order order = new Order(customerName, cart.getItems(), cart.getTotalAmount());
        orders.add(order);
        order.printOrderSummary();
        cart.clearCart();
    }
}