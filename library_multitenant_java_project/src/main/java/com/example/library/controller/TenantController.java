package com.example.library.controller;

import com.example.library.model.Tenant;
import com.example.library.repo.TenantRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tenants")
public class TenantController {
    private final TenantRepository repo;
    public TenantController(TenantRepository repo) { this.repo = repo; }

    @GetMapping
    public List<Tenant> list() { return repo.findAll(); }

    @PostMapping
    public Tenant create(@RequestBody Tenant t) { return repo.save(t); }
}
