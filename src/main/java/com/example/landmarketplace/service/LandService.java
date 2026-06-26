package com.example.landmarketplace.service;

import com.example.landmarketplace.entity.Land;
import com.example.landmarketplace.repository.LandRepo;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class LandService {

    private final LandRepo landRepo;

    public LandService(LandRepo landRepo) {
        this.landRepo = landRepo;
    }
    public Land save(Land land) {
        return landRepo.save(land);
    }
    public Optional<Land> getLandById(Long id) {
        return landRepo.findById(id);
    }
    public void deleteLand(Long id) {
        landRepo.deleteById(id);
    }
    public Page<Land> findAll(Pageable pageable) {
        return landRepo.findAll(pageable);
    }

}