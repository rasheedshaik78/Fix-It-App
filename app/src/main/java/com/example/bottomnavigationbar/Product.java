// Product.java
package com.example.bottomnavigationbar;

public class Product {
    private String name;
    private long price;
    private String imageUrl;

    public Product() {
        // Needed for Firebase
    }

    public Product(String name, long price, String imageUrl) {
        this.name = name;
        this.price = price;
        this.imageUrl = imageUrl;
    }

    public String getName() {
        return name;
    }

    public long getPrice() {
        return price;
    }

    public String getImageUrl() {
        return imageUrl;
    }
}
