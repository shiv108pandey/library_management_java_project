package com.example.library.controller;

import com.example.library.model.User;
import com.example.library.model.Tenant;
import com.example.library.repo.TenantRepository;
import com.example.library.repo.UserRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserRepository userRepo;
    private final TenantRepository tenantRepo;
    public UserController(UserRepository userRepo, TenantRepository tenantRepo) { this.userRepo = userRepo; this.tenantRepo = tenantRepo; }

    @GetMapping
    public List<User> list() { return userRepo.findAll(); }

    @PostMapping
    public User create(@RequestBody UserDto dto) {
        Optional<Tenant> t = tenantRepo.findById(dto.tenantId);
        Tenant tenant = t.orElseThrow();
        User u = new User(dto.username, dto.role, tenant);
        return userRepo.save(u);
    }

    static class UserDto { public String username; public String role; public Long tenantId; }
}
