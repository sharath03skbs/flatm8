package com.flatm8.backend.building;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.flatm8.backend.common.ResourceNotFoundException;

@Service
public class BuildingService {
    private final BuildingRepository buildingRepository;

    public BuildingService(BuildingRepository buildingRepository) {
        this.buildingRepository = buildingRepository;
    }

    @Transactional(readOnly = true)
    public Building buildingByIdOrThrow(Long id) {
        return buildingRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Building", id));
    }
}
