package com.example.moduluap.util;

import com.example.moduluap.model.Order;
import com.example.moduluap.model.History;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class CsvManager {

    private static final Path DATA_DIR = Path.of("data");
    private static final Path ORDERS_FILE =
            DATA_DIR.resolve("orders.csv");
    private static final Path HISTORY_FILE =
            DATA_DIR.resolve("history.csv");

    private String escape(String value) {
        return "\"" + value.replace("\"", "\"\"") + "\"";
    }

    private List<String> parseCsv(String line) {
        List<String> result = new ArrayList<>();
        StringBuilder field = new StringBuilder();
        boolean quoted = false;

        for (int i = 0; i < line.length(); i++) {
            char ch = line.charAt(i);

            if (ch == '"') {
                if (quoted && i + 1 < line.length()
                        && line.charAt(i + 1) == '"') {
                    field.append('"');
                    i++;
                } else {
                    quoted = !quoted;
                }
            } else if (ch == ',' && !quoted) {
                result.add(field.toString());
                field.setLength(0);
            } else {
                field.append(ch);
            }
        }

        if (quoted) {
            throw new IllegalArgumentException("Format CSV tidak valid.");
        }

        result.add(field.toString());
        return result;
    }

    public void saveOrders(List<Order> orders) throws IOException {
        Files.createDirectories(DATA_DIR);

        List<String> lines = new ArrayList<>();
        lines.add("id,customer,food,price,quantity,time");

        for (Order o : orders) {
            lines.add(
                    o.getId() + "," +
                            escape(o.getCustomer()) + "," +
                            escape(o.getFood()) + "," +
                            o.getPrice() + "," +
                            o.getQuantity() + "," +
                            o.getTime()
            );
        }

        Files.write(ORDERS_FILE, lines, StandardCharsets.UTF_8);
    }

    public void saveHistory(List<History> histories)
            throws IOException {
        Files.createDirectories(DATA_DIR);

        List<String> lines = new ArrayList<>();
        lines.add("time,action,id,summary");

        for (History h : histories) {
            lines.add(
                    h.getTime() + "," +
                            escape(h.getAction()) + "," +
                            h.getOrderId() + "," +
                            escape(h.getSummary())
            );
        }

        Files.write(HISTORY_FILE, lines, StandardCharsets.UTF_8);
    }

    public List<Order> loadOrders() throws IOException {
        List<Order> orders = new ArrayList<>();

        if (!Files.exists(ORDERS_FILE)) {
            return orders;
        }

        List<String> lines =
                Files.readAllLines(ORDERS_FILE, StandardCharsets.UTF_8);

        for (int i = 1; i < lines.size(); i++) {
            try {
                List<String> c = parseCsv(lines.get(i));

                if (c.size() != 6) continue;

                orders.add(new Order(
                        Integer.parseInt(c.get(0)),
                        c.get(1),
                        c.get(2),
                        Integer.parseInt(c.get(3)),
                        Integer.parseInt(c.get(4)),
                        LocalDateTime.parse(c.get(5))
                ));
            } catch (RuntimeException ex) {
                System.err.println("Baris pesanan dilewati: " + (i + 1));
            }
        }

        return orders;
    }

    public List<History> loadHistory() throws IOException {
        List<History> histories = new ArrayList<>();

        if (!Files.exists(HISTORY_FILE)) {
            return histories;
        }

        List<String> lines =
                Files.readAllLines(HISTORY_FILE, StandardCharsets.UTF_8);

        for (int i = 1; i < lines.size(); i++) {
            try {
                List<String> c = parseCsv(lines.get(i));

                if (c.size() != 4) continue;

                histories.add(new History(
                        LocalDateTime.parse(c.get(0)),
                        c.get(1),
                        Integer.parseInt(c.get(2)),
                        c.get(3)
                ));
            } catch (RuntimeException ex) {
                System.err.println("Baris riwayat dilewati: " + (i + 1));
            }
        }

        return histories;
    }
}
