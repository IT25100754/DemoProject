package com.example.demoproject.Model;

public class User {
    protected String userId;
    protected String name;
    protected String email;
    protected String password;

    public boolean login() {
        return true;
    }

    public void logout() {
        System.out.println("Logged out");
    }

}
