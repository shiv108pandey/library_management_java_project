package com.example.library.model;

import jakarta.persistence.*;

@Entity
@Table(name = "users")
public class User {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String username;
    private String role; // ADMIN, LIBRARIAN, CUSTOMER
    @ManyToOne
    private Tenant tenant;

    public User() {}
    public User(String username, String role, Tenant tenant) { this.username = username; this.role = role; this.tenant = tenant; }

    public Long getId() { return id; }
    public String getUsername() { return username; }
    public String getRole() { return role; }
    public Tenant getTenant() { return tenant; }
    public void setUsername(String username) { this.username = username; }
    public void setRole(String role) { this.role = role; }
    public void setTenant(Tenant tenant) { this.tenant = tenant; }
}
