package com.ecommerce;

import java.util.ArrayList;
import java.util.List;

public class Order {
    private static int counter = 1001;
    private int orderId;
    private String customerName;
    private List<CartItem> orderItems;
    private double totalAmount;
    private String status;

    public Order(String customerName, List<CartItem> items, double totalAmount) {
        this.orderId = counter++;
        this.customerName = customerName;
        this.orderItems = new ArrayList<>(items);
        this.totalAmount = totalAmount;
        this.status = "CONFIRMED";
    }

    public void printOrderSummary() {
        System.out.println("\n=== Order Confirmed ===");
        System.out.println("Order ID   : ORD" + orderId);
        System.out.println("Customer   : " + customerName);
        System.out.println("Status     : " + status);
        for (CartItem item : orderItems) {
            System.out.println("  - " + item);
        }
        System.out.println("Paid Total : Rs." + totalAmount);
        System.out.println("=======================");
    }
}