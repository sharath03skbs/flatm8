package com.flatm8.backend.flat;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

interface FlatRepository extends JpaRepository<Flat, Long> {
    boolean existsByBuildingIdAndFlatNumber(Long buildingId, String flatNumber);
    List<Flat> findByBuildingId(Long buildingId);   
}
