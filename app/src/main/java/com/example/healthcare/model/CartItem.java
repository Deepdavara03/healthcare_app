package com.example.healthcare.model;

public class CartItem {
    private int id;
    private String username;
    private String product;
    private float price;
    private int quantity;
    private String otype;

    public CartItem() {
    }

    public CartItem(int id, String username, String product, float price, int quantity, String otype) {
        this.id = id;
        this.username = username;
        this.product = product;
        this.price = price;
        this.quantity = quantity;
        this.otype = otype;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getProduct() {
        return product;
    }

    public void setProduct(String product) {
        this.product = product;
    }

    public float getPrice() {
        return price;
    }

    public void setPrice(float price) {
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getOtype() {
        return otype;
    }

    public void setOtype(String otype) {
        this.otype = otype;
    }

    public float getTotalItemPrice() {
        return price * (quantity > 0 ? quantity : 1);
    }
}
