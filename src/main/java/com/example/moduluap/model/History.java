package com.example.moduluap.model;

import java.time.LocalDateTime;

public class History {
    private final LocalDateTime time;
    private final String action;
    private final int orderId;
    private final String summary;

    public History(LocalDateTime time, String action,
                   int orderId, String summary) {
        this.time = time;
        this.action = action;
        this.orderId = orderId;
        this.summary = summary;
    }

    public LocalDateTime getTime() {
        return time;
    }

    public String getAction() {
        return action;
    }

    public int getOrderId() {
        return orderId;
    }

    public String getSummary() {
        return summary;
    }
}
