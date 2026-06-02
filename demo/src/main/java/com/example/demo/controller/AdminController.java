package com.example.demo.controller;

import com.example.demo.entity.Admin;
import com.example.demo.repository.AdminRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin")
@CrossOrigin("*")
public class AdminController {

    private final AdminRepository adminRepository;

    public AdminController(AdminRepository adminRepository) {
        this.adminRepository = adminRepository;
    }

    @GetMapping("/test")
    public String test() {
        return "Admin Controller Working";
    }

    @PostMapping("/login")
    public String login(@RequestBody Admin admin) {

        Admin existing = adminRepository.findByUsernameAndPassword(
                admin.getUsername(),
                admin.getPassword()
        );

        if (existing != null) {
            return "Login Successful";
        }

        return "Invalid Credentials";
    }
}