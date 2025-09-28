package com.ozcan.rental.model;

import java.time.LocalDate;

public class User {
    private int id;
    private String name;
    private String email;
    private String passwordHash;  // Şifre artık hashlenmiş olarak saklanacak
    private String role;          // "ADMIN", "CUSTOMER", "CORPORATE"
    private boolean isCorporate;
    private LocalDate dateOfBirth;

    public User(int id, String name, String email, String passwordHash, String role, boolean isCorporate, LocalDate dateOfBirth) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.passwordHash = passwordHash;
        this.role = role;
        this.isCorporate = isCorporate;
        this.dateOfBirth = dateOfBirth;
    }

    // Getter & Setter
    public int getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPasswordHash() { return passwordHash; }
    public String getRole() { return role; }
    public boolean isCorporate() { return isCorporate; }
    public LocalDate getDateOfBirth() { return dateOfBirth; }

    @Override
    public String toString() {
        return id + " | " + name + " | " + email + " | " + role;
    }
}
