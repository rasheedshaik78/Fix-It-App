package com.example.bottomnavigationbar;

public class ServiceModel {
    private String name;
    private int image;

    public ServiceModel(String name, int image) {
        this.name = name;
        this.image = image;
    }

    public String getName() {
        return name;
    }

    public int getImage() {
        return image;
    }
}

