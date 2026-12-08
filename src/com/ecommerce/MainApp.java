package com.ecommerce;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== ONLINE SHOPPING MANAGEMENT SYSTEM =====");
            System.out.println("1. View Products");
            System.out.println("2. Add Product");
            System.out.println("3. Place Order");
            System.out.println("4. View Orders");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    viewProducts();
                    break;
                case 2:
                    addProduct(sc);
                    break;
                case 3:
                    placeOrder(sc);
                    break;
                case 4:
                    viewOrders();
                    break;
                case 5:
                    System.out.println("Thank you! Project session closed.");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice. Try 1 to 5.");
            }
        }
    }

    private static void viewProducts() {
        String sql = "SELECT id, name, price, stock FROM products";
        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n--- PRODUCTS ---");
            System.out.println("ID | Name | Price | Stock");
            while (rs.next()) {
                System.out.println(
                    rs.getInt("id") + " | " +
                    rs.getString("name") + " | ₹" +
                    rs.getInt("price") + " | " +
                    rs.getInt("stock")
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void addProduct(Scanner sc) {
        System.out.print("Product Name: ");
        String name = sc.nextLine();
        System.out.print("Price (int): ");
        int price = sc.nextInt();
        System.out.print("Stock (int): ");
        int stock = sc.nextInt();

        String sql = "INSERT INTO products (name, price, stock) VALUES (?, ?, ?)";
        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setInt(2, price);
            ps.setInt(3, stock);
            ps.executeUpdate();
            System.out.println("Product added successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void placeOrder(Scanner sc) {
        viewProducts();
        System.out.print("\nCustomer Name: ");
        String customerName = sc.nextLine();
        System.out.print("Enter Product ID: ");
        int productId = sc.nextInt();
        System.out.print("Enter Quantity: ");
        int qty = sc.nextInt();

        String selectSql = "SELECT price, stock FROM products WHERE id = ?";
        String updateStockSql = "UPDATE products SET stock = stock - ? WHERE id = ? AND stock >= ?";
        String insertOrderSql = "INSERT INTO orders (customer_name, total_amount) VALUES (?, ?)";

        try (Connection con = DbConnection.getConnection()) {
            con.setAutoCommit(false);

            int price = 0;
            int stock = 0;

            try (PreparedStatement psSelect = con.prepareStatement(selectSql)) {
                psSelect.setInt(1, productId);
                try (ResultSet rs = psSelect.executeQuery()) {
                    if (rs.next()) {
                        price = rs.getInt("price");
                        stock = rs.getInt("stock");
                    } else {
                        System.out.println("Product not found!");
                        con.rollback();
                        return;
                    }
                }
            }

            if (qty <= 0 || qty > stock) {
                System.out.println("Invalid or insufficient stock!");
                con.rollback();
                return;
            }

            try (PreparedStatement psUpdate = con.prepareStatement(updateStockSql)) {
                psUpdate.setInt(1, qty);
                psUpdate.setInt(2, productId);
                psUpdate.setInt(3, qty);
                psUpdate.executeUpdate();
            }

            int totalAmount = price * qty;
            try (PreparedStatement psOrder = con.prepareStatement(insertOrderSql)) {
                psOrder.setString(1, customerName);
                psOrder.setInt(2, totalAmount);
                psOrder.executeUpdate();
            }

            con.commit();
            System.out.println("Order placed! Total Amount: ₹" + totalAmount);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void viewOrders() {
        String sql = "SELECT id, customer_name, total_amount, created_at FROM orders ORDER BY id DESC";
        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n--- ORDERS ---");
            System.out.println("Order ID | Customer | Total | Date");
            while (rs.next()) {
                System.out.println(
                    rs.getInt("id") + " | " +
                    rs.getString("customer_name") + " | ₹" +
                    rs.getInt("total_amount") + " | " +
                    rs.getTimestamp("created_at")
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}