package com.example.healthcare.model;

public class LabTestModel {
    private String name;
    private String details;
    private float price;

    public LabTestModel(String name, String details, float price) {
        this.name = name;
        this.details = details;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public String getDetails() {
        return details;
    }

    public float getPrice() {
        return price;
    }
}
