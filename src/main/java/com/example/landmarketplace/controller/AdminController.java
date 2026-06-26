package com.example.landmarketplace.controller;

import com.example.landmarketplace.repository.LandRepo;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
/*
@Controller
@RequestMapping("/admin")
public class AdminController {

    private final LandRepo landRepo;
    private final UserRepository userRepository;

    public AdminController(LandRepo landRepo, UserRepository userRepository) {
        this.landRepo = landRepo;
        this.userRepository = userRepository;
    }
}
@GetMapping("/dashboard")
public String adminDashboard(@RequestParam(required = false) String keyword,
                             @RequestParam(required = false) String status,
                             Model model) {
    model.addAttribute("totalLands", landRepo.count());
    model.addAttribute("totalUsers", userRepository.count());

    model.addAttribute("lands", landRepo.findAll());

    return "admin-dashboard";
}

 */
