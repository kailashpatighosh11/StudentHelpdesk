package com.shadowfox.helpdesk.model;

public class User {
    private final String name;
    private final String email;

    public User(String name, String email) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Name cannot be empty.");
        if (email == null || !email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$"))
            throw new IllegalArgumentException("Enter a valid email address.");
        this.name = name.trim();
        this.email = email.trim();
    }
    public String getName() { return name; }
    public String getEmail() { return email; }
    @Override public String toString() { return name + " (" + email + ")"; }
}
