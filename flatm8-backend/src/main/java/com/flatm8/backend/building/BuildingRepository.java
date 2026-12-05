package com.flatm8.backend.building;

import org.springframework.data.jpa.repository.JpaRepository;

interface BuildingRepository extends JpaRepository<Building,Long> {
    
}
