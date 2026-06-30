package com.example.landmarketplace.controller;

import com.example.landmarketplace.entity.Land;
import com.example.landmarketplace.repository.LandRepo;
import com.example.landmarketplace.repository.UserRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final LandRepo landRepo;
    private final UserRepository userRepository;

    public AdminController(LandRepo landRepo, UserRepository userRepository) {
        this.landRepo = landRepo;
        this.userRepository = userRepository;
    }


    @GetMapping("/dashboard")
    public String adminDashboard(@RequestParam(required = false) String keyword,
                                 @RequestParam(required = false) String status,
                                 Model model) {
        model.addAttribute("totalLands", landRepo.count());
        model.addAttribute("totalUsers", userRepository.count());

        List<Land> allLands = landRepo.findAll();
        List<Land> filteredLands = allLands.stream().filter(land -> {
            boolean matchesKeyword = (keyword == null || keyword.isEmpty()) ||
                    (land.getTitle() != null && land.getTitle().toLowerCase().contains(keyword.toLowerCase()));
            boolean matchesStatus = (status == null || status.isEmpty()) ||
                    status.equalsIgnoreCase(land.getStatus());
            return matchesKeyword && matchesStatus;
        }).collect(Collectors.toList());

        model.addAttribute("lands", filteredLands);
        return "admin-dashboard";
    }


    @GetMapping("/lands/add")
    public String showAddLandForm(Model model) {
        model.addAttribute("land", new Land());
        return "add-land";
    }


    @PostMapping("/lands/save")
    public String saveLand(@ModelAttribute Land land) {
        if (land.getStatus() == null || land.getStatus().isEmpty()) {
            land.setStatus("AVAILABLE");
        }
        landRepo.save(land);
        return "redirect:/admin/dashboard";

    }

    @PostMapping("/lands/delete/{id}")
    public String deleteLand(@PathVariable Long id) {
        landRepo.deleteById(id);
        return "redirect:/admin/dashboard";
    }

    @PostMapping("/lands/status/{id}")
    public String toggleStatus(@PathVariable Long id) {
        Land land = landRepo.findById(id).orElseThrow();
        String currentStatus = (land.getStatus() == null) ? "AVAILABLE" : land.getStatus();
        land.setStatus("AVAILABLE".equalsIgnoreCase(currentStatus) ? "SOLD" : "AVAILABLE");
        landRepo.save(land);
        return "redirect:/admin/dashboard";
    }
}