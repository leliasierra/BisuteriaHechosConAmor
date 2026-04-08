package com.evidencia.bisuteriahechosconamor.data.model;

public class Product {
    private String id;
    private String name;
    private String material;
    private String category;
    private double price;
    private int stock;
    private int minStock;

    public Product(String id, String name, String material, String category, double price, int stock, int minStock) {
        this.id = id;
        this.name = name;
        this.material = material;
        this.category = category;
        this.price = price;
        this.stock = stock;
        this.minStock = minStock;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getMaterial() { return material; }
    public void setMaterial(String material) { this.material = material; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }

    public int getMinStock() { return minStock; }
    public void setMinStock(int minStock) { this.minStock = minStock; }

    @Override
    public String toString() {
        return name + " ($" + price + ") - Stock: " + stock;
    }
}
