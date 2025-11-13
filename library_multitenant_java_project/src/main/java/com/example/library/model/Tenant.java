package com.example.library.model;

import jakarta.persistence.*;

@Entity
@Table(name = "tenants")
public class Tenant {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String domain;

    public Tenant() {}
    public Tenant(String name, String domain) { this.name = name; this.domain = domain; }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getDomain() { return domain; }
    public void setName(String name) { this.name = name; }
    public void setDomain(String domain) { this.domain = domain; }
}
