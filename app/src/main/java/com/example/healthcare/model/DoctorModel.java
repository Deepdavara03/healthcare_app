package com.example.healthcare.model;

public class DoctorModel {
    private String name;
    private String address;
    private String experience;
    private String mobile;
    private String fees;
    private String category;

    public DoctorModel(String name, String address, String experience, String mobile, String fees, String category) {
        this.name = name;
        this.address = address;
        this.experience = experience;
        this.mobile = mobile;
        this.fees = fees;
        this.category = category;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public String getExperience() {
        return experience;
    }

    public String getMobile() {
        return mobile;
    }

    public String getFees() {
        return fees;
    }

    public String getCategory() {
        return category;
    }
}
