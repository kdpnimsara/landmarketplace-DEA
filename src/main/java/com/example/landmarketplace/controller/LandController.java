package com.example.landmarketplace.controller;

import com.example.landmarketplace.entity.Land;
import com.example.landmarketplace.service.LandService;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.data.domain.*;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.*;
import java.util.stream.Collectors;

@Controller
@RequestMapping
public class LandController {

    private final LandService landService;

    public LandController(LandService landService) {
        this.landService = landService;
    }

    // =========================================================
    // 1. Web Page Methods (Thymeleaf/UI)
    // =========================================================

    @GetMapping("/")
    public String getAllLands(
            @RequestParam(required = false) String location,
            @RequestParam(required = false) String landType,
            @RequestParam(required = false) String status,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id,desc") String[] sort,
            Model model) {

        Sort.Direction direction = sort[1].equalsIgnoreCase("desc") ? Sort.Direction.DESC : Sort.Direction.ASC;
        Pageable pageable = PageRequest.of(page, size, Sort.by(direction, sort[0]));

        Page<Land> landPage = landService.findAll(Pageable.unpaged());
        List<Land> filtered = landPage.getContent().stream()
                .filter(l -> location == null || location.isBlank() || (l.getLocation() != null && l.getLocation().toLowerCase().contains(location.toLowerCase())))
                .filter(l -> landType == null || landType.isBlank() || (l.getLandType() != null && l.getLandType().equalsIgnoreCase(landType)))
                .filter(l -> status == null || status.isBlank() || (l.getStatus() != null && l.getStatus().equals(status)))
                .collect(Collectors.toList());

        if ("price".equalsIgnoreCase(sort[0])) {
            Comparator<Land> cmp = Comparator.comparing(l -> l.getPrice() == null ? 0.0 : l.getPrice());
            if (direction == Sort.Direction.DESC) cmp = cmp.reversed();
            filtered.sort(cmp);
        }

        int start = Math.min((int) pageable.getOffset(), filtered.size());
        int end = Math.min(start + pageable.getPageSize(), filtered.size());
        List<Land> pageContent = start >= end ? Collections.emptyList() : filtered.subList(start, end);
        Page<Land> resultPage = new PageImpl<>(pageContent, pageable, filtered.size());

        model.addAttribute("lands", resultPage.getContent());
        return "index";
    }

    @GetMapping("/lands/add")
    public String showAddLandForm(Model model) {
        model.addAttribute("land", new Land());
        return "add-land";
    }

    @PostMapping("/lands/add")
    public String addLand(@Valid @ModelAttribute("land") Land land, BindingResult result, @AuthenticationPrincipal UserDetails userDetails) {
        if (result.hasErrors()) return "add-land";
        landService.save(land);
        return "redirect:/?success=true";
    }

    @GetMapping("/lands/{id}")
    public String getLandDetails(@PathVariable Long id, Model model) {
        return landService.getLandById(id).map(land -> {
            model.addAttribute("land", land);
            return "land-details";
        }).orElse("redirect:/?notfound=true");
    }

    @GetMapping("/lands/export/csv")
    public void exportToCSV(HttpServletResponse response) throws IOException {
        response.setContentType("text/csv");
        response.setHeader("Content-Disposition", "attachment; filename=lands_report.csv");
        List<Land> lands = landService.findAll(PageRequest.of(0, 1000, Sort.by(Sort.Direction.DESC, "id"))).getContent();
        PrintWriter writer = response.getWriter();
        writer.println("ID,Title,Location,Price,Size,Status");
        for (Land land : lands) {
            writer.println(String.format("%d,%s,%s,%.2f,%.2f,%s", land.getId(),
                    land.getTitle().replace(",", " "), land.getLocation().replace(",", " "),
                    land.getPrice(), land.getSize(), land.getStatus()));
        }
        writer.flush();
        writer.close();
    }

    // =========================================================
    // 2. API Methods (Postman/Frontend)
    // =========================================================

    @GetMapping("/api/lands")
    @ResponseBody
    public List<Land> getLandsApi() {
        return landService.findAll(Pageable.unpaged()).getContent();
    }

    @PostMapping("/api/lands/save")
    @ResponseBody
    public Land addLandApi(@RequestBody Land land) {
        return landService.save(land);
    }

    @DeleteMapping("/api/lands/{id}")
    @ResponseBody
    public String deleteLandApi(@PathVariable Long id) {
        landService.deleteLand(id);
        return "Land deleted successfully";
    }
}