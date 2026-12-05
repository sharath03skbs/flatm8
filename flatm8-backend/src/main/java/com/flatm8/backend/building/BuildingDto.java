package com.flatm8.backend.building;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class BuildingDto {
    public record CreateBuildingRequest(@NotBlank  @Size (max=50) String name,@Size (max=200) String address) {}

    public record BuildingResponse(Long id, String name, String address) {
        static BuildingResponse from(Building building) {
            return new BuildingResponse(building.getId(), building.getName(), building.getAddress());
        }
    }

}
