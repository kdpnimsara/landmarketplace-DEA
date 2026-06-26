package com.example.landmarketplace.service;

import com.example.landmarketplace.repository.LandRepo;
import org.springframework.stereotype.Service;

@Service
public class LandService {

    private final LandRepo landRepo;

    public LandService(LandRepo landRepo) {
        this.landRepo = landRepo;
    }
}