package com.example.bottomnavigationbar;

public class OrderModel {
    private String orderId;
    private String orderDate;
    private String orderStatus;

    // ✅ Add this empty constructor
    public OrderModel() {
    }

    public OrderModel(String orderId, String orderDate, String orderStatus) {
        this.orderId = orderId;
        this.orderDate = orderDate;
        this.orderStatus = orderStatus;
    }

    public String getOrderId() {
        return orderId;
    }

    public String getOrderDate() {
        return orderDate;
    }

    public String getOrderStatus() {
        return orderStatus;
    }
}
