package com.example.bottomnavigationbar;

public class UserData {
    public String username, email, address;

    public UserData() {
        // Default constructor required for calls to DataSnapshot.getValue(UserData.class)
    }

    public UserData(String username, String email, String address) {
        this.username = username;
        this.email = email;
        this.address = address;
    }
}
