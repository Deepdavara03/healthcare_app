package com.example.healthcare.model;

public class HealthArticleModel {
    private String title;
    private int imageResId;
    private String content;

    public HealthArticleModel(String title, int imageResId, String content) {
        this.title = title;
        this.imageResId = imageResId;
        this.content = content;
    }

    public String getTitle() {
        return title;
    }

    public int getImageResId() {
        return imageResId;
    }

    public String getContent() {
        return content;
    }
}
