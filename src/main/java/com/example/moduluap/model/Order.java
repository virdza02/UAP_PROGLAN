package com.example.moduluap.model;

import java.time.LocalDateTime;

public class Order {
    private final int id;
    private String customer;
    private String food;
    private int price;
    private int quantity;
    private LocalDateTime time;

    public Order(int id, String customer, String food,
                 int price, int quantity, LocalDateTime time) {
        this.id = id;
        this.customer = customer;
        this.food = food;
        this.price = price;
        this.quantity = quantity;
        this.time = time;
    }

    public int getId() {
        return id;
    }

    public String getCustomer() {
        return customer;
    }

    public String getFood() {
        return food;
    }

    public int getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public LocalDateTime getTime() {
        return time;
    }

    public long getTotal() {
        return (long) price * quantity;
    }

    public void update(String customer, String food,
                       int price, int quantity) {
        this.customer = customer;
        this.food = food;
        this.price = price;
        this.quantity = quantity;
        this.time = LocalDateTime.now();
    }
}
