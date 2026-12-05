package com.flatm8.backend.flat;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.flatm8.backend.building.Building;
import com.flatm8.backend.building.BuildingService;
import com.flatm8.backend.common.ResourceNotFoundException;
import com.flatm8.backend.flat.FlatDto.CreateFlatRequest;
import com.flatm8.backend.flat.FlatDto.FlatResponse;

@Service
public class FlatService {
    private final FlatRepository flatRepository;
    private final BuildingService buildingService;

    public FlatService(BuildingService buildingService, FlatRepository flatRepository) {
        this.flatRepository = flatRepository;
        this.buildingService = buildingService;
    }

    @Transactional
    public FlatResponse create(CreateFlatRequest request) {
        // Check if the building exists
        Building building = buildingService.buildingByIdOrThrow(request.buildingId());

        // Reject duplicates
        if (flatRepository.existsByBuildingIdAndFlatNumber(building.getId(), request.flatNumber())) {
            throw new IllegalStateException("Flat with this number already exists in the building.");
        }

        // Save the new flat
        Flat flat = new Flat(building, request.flatNumber(), request.floorNumber());
        Flat savedFlat = flatRepository.save(flat);

        // Return a DTO
        return FlatDto.FlatResponse.from(savedFlat);
    }

    @Transactional(readOnly = true)
    public List<FlatResponse> listByBuilding(Long buildingId) {
        // Check if the building exists
        buildingService.buildingByIdOrThrow(buildingId);

        // Fetch flats and convert to DTOs
        return flatRepository.findByBuildingId(buildingId)
                .stream()
                .map(FlatDto.FlatResponse::from)
                .toList();
    }

    public FlatResponse getById(Long id) {
        Flat flat = flatRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Flat", id));

        return FlatResponse.from(flat);
    }

}
