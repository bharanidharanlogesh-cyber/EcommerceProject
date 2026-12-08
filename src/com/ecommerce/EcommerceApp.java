package com.ecommerce;

import java.util.Scanner;

public class EcommerceApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StoreService store = new StoreService();
        ShoppingCart cart = new ShoppingCart();

        System.out.print("Enter Customer Name: ");
        String customerName = sc.nextLine();

        while (true) {
            System.out.println("\n1. Browse Products");
            System.out.println("2. Add Product to Cart");
            System.out.println("3. View Cart");
            System.out.println("4. Place Order");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    store.showProducts();
                    break;
                case 2:
                    store.showProducts();
                    System.out.print("Enter Product ID: ");
                    int pid = sc.nextInt();
                    Product selected = store.findProductById(pid);
                    if (selected == null) {
                        System.out.println("Invalid Product ID!");
                        break;
                    }
                    System.out.print("Enter Quantity: ");
                    int qty = sc.nextInt();
                    cart.addItem(selected, qty);
                    break;
                case 3:
                    cart.viewCart();
                    break;
                case 4:
                    store.placeOrder(customerName, cart);
                    break;
                case 5:
                    System.out.println("Thank you for shopping!");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}