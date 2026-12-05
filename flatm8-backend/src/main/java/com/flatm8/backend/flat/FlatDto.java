package com.flatm8.backend.flat;

import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class FlatDto {
    
    public record CreateFlatRequest(
        @NotNull Long buildingId,
        @NotBlank @Size(max = 10) String flatNumber,
        @NotNull @Min(0) @Max(30) Integer floorNumber
    ) {}

    public record FlatResponse(Long id,String flatNumber,int floorNumber){
        static FlatResponse from(Flat flat) {
            return new FlatResponse(flat.getId(), flat.getFlatNumber(), flat.getFloorNumber());
        }
    }
}
