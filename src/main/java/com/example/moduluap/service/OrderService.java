package com.example.moduluap.service;

import com.example.moduluap.model.Order;
import com.example.moduluap.model.History;
import com.example.moduluap.util.CsvManager;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class OrderService {

    private final List<Order> orders = new ArrayList<>();
    private final List<History> histories = new ArrayList<>();
    private final CsvManager csvManager = new CsvManager();

    private int nextId = 1;

    public OrderService() throws IOException {
        orders.addAll(csvManager.loadOrders());
        histories.addAll(csvManager.loadHistory());

        for (Order o : orders) {
            nextId = Math.max(nextId, o.getId() + 1);
        }
    }

    public List<Order> getOrders() {
        return orders.stream()
                .sorted(Comparator.comparingInt(Order::getId))
                .toList();
    }

    public List<History> getHistories() {
        List<History> result = new ArrayList<>(histories);
        result.sort(Comparator.comparing(History::getTime).reversed());
        return result;
    }

    public void addOrder(String customer, String food,
                         int price, int quantity) throws IOException {

        validate(customer, food, price, quantity);

        Order order = new Order(
                nextId, customer, food, price, quantity,
                LocalDateTime.now()
        );

        orders.add(order);
        histories.add(new History(
                order.getTime(), "Tambah",
                order.getId(), summary(order)
        ));

        saveAll();
        nextId++;
    }

    public void updateOrder(int id, String customer, String food,
                            int price, int quantity) throws IOException {

        validate(customer, food, price, quantity);

        Order order = findById(id);

        if (order == null) {
            throw new IllegalArgumentException("Pesanan tidak ditemukan.");
        }

        order.update(customer, food, price, quantity);

        histories.add(new History(
                order.getTime(), "Ubah",
                order.getId(), summary(order)
        ));

        saveAll();
    }

    public void deleteOrder(int id) throws IOException {
        Order order = findById(id);

        if (order == null) {
            throw new IllegalArgumentException("Pesanan tidak ditemukan.");
        }

        orders.remove(order);

        histories.add(new History(
                LocalDateTime.now(), "Hapus",
                id, summary(order)
        ));

        saveAll();
    }

    public Order findById(int id) {
        return orders.stream()
                .filter(o -> o.getId() == id)
                .findFirst()
                .orElse(null);
    }

    private void validate(String customer, String food,
                          int price, int quantity) {

        if (customer == null || customer.isBlank()
                || food == null || food.isBlank()) {
            throw new IllegalArgumentException(
                    "Nama pelanggan dan makanan wajib diisi."
            );
        }

        if (customer.length() > 50 || food.length() > 50) {
            throw new IllegalArgumentException(
                    "Nama maksimal 50 karakter."
            );
        }

        if (price <= 0 || quantity <= 0) {
            throw new IllegalArgumentException(
                    "Harga dan jumlah harus lebih dari nol."
            );
        }

        Math.multiplyExact(price, quantity);
    }

    private String summary(Order o) {
        return o.getCustomer() + " - " + o.getFood()
                + " (" + o.getQuantity() + " x Rp"
                + o.getPrice() + ")";
    }

    private void saveAll() throws IOException {
        csvManager.saveOrders(orders);
        csvManager.saveHistory(histories);
    }
}
