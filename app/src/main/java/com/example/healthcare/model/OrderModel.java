package com.example.healthcare.model;

public class OrderModel {
    private int id;
    private String username;
    private String fullname;
    private String address;
    private String contactno;
    private int pincode;
    private String date;
    private String time;
    private float amount;
    private String otype;
    private String status; // "CONFIRMED", "PENDING", "CANCELLED", "DELIVERED"

    public OrderModel() {
    }

    public OrderModel(int id, String username, String fullname, String address, String contactno, int pincode, String date, String time, float amount, String otype, String status) {
        this.id = id;
        this.username = username;
        this.fullname = fullname;
        this.address = address;
        this.contactno = contactno;
        this.pincode = pincode;
        this.date = date;
        this.time = time;
        this.amount = amount;
        this.otype = otype;
        this.status = status;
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

    public String getFullname() {
        return fullname;
    }

    public void setFullname(String fullname) {
        this.fullname = fullname;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getContactno() {
        return contactno;
    }

    public void setContactno(String contactno) {
        this.contactno = contactno;
    }

    public int getPincode() {
        return pincode;
    }

    public void setPincode(int pincode) {
        this.pincode = pincode;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public float getAmount() {
        return amount;
    }

    public void setAmount(float amount) {
        this.amount = amount;
    }

    public String getOtype() {
        return otype;
    }

    public void setOtype(String otype) {
        this.otype = otype;
    }

    public String getStatus() {
        return status != null && !status.isEmpty() ? status : "CONFIRMED";
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
