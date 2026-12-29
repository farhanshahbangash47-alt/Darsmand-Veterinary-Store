package com.example.drsamandveternierystore.model;

public class Product {
    private int id;
    private String name;
    private String code;
    private String category;
    private double purchasePrice;
    private double salePrice;
    private int stock;
    private String batchNo;
    private String supplier;
    private String expiryDate;
    private String status; // "In Stock", "Expiring Soon", "Low Stock"

    public Product(int id, String name, String code, String category, double purchasePrice, double salePrice, int stock, String batchNo, String supplier, String expiryDate, String status) {
        this.id = id;
        this.name = name;
        this.code = code;
        this.category = category;
        this.purchasePrice = purchasePrice;
        this.salePrice = salePrice;
        this.stock = stock;
        this.batchNo = batchNo;
        this.supplier = supplier;
        this.expiryDate = expiryDate;
        this.status = status;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public double getPurchasePrice() { return purchasePrice; }
    public void setPurchasePrice(double purchasePrice) { this.purchasePrice = purchasePrice; }

    public double getSalePrice() { return salePrice; }
    public void setSalePrice(double salePrice) { this.salePrice = salePrice; }

    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }

    public String getBatchNo() { return batchNo; }
    public void setBatchNo(String batchNo) { this.batchNo = batchNo; }

    public String getSupplier() { return supplier; }
    public void setSupplier(String supplier) { this.supplier = supplier; }

    public String getExpiryDate() { return expiryDate; }
    public void setExpiryDate(String expiryDate) { this.expiryDate = expiryDate; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
