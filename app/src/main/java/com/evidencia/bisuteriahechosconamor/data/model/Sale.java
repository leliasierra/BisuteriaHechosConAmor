package com.evidencia.bisuteriahechosconamor.data.model;

import java.util.Date;

public class Sale {
    private String id;
    private String productId;
    private String productName;
    private int quantity;
    private double unitPrice;
    private double total;
    private Date date;

    public Sale(String id, String productId, String productName, int quantity, double unitPrice) {
        this.id = id;
        this.productId = productId;
        this.productName = productName;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        this.total = quantity * unitPrice;
        this.date = new Date();
    }

    // Getters
    public String getId() { return id; }
    public String getProductId() { return productId; }
    public String getProductName() { return productName; }
    public int getQuantity() { return quantity; }
    public double getUnitPrice() { return unitPrice; }
    public double getTotal() { return total; }
    public Date getDate() { return date; }
}
