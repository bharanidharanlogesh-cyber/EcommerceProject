package com.ecommerce;

public class Customer {
    private int customerId;
    private String name;
    private String email;
    private String city;

    public Customer(int customerId, String name, String email, String city) {
        this.customerId = customerId;
        this.name = name;
        this.email = email;
        this.city = city;
    }

    public int getCustomerId() {
        return customerId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getCity() {
        return city;
    }

    @Override
    public String toString() {
        return customerId + " | " + name + " | " + email + " | " + city;
    }
}