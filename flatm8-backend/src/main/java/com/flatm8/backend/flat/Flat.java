package com.flatm8.backend.flat;
import java.time.Instant;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import com.flatm8.backend.building.Building;

import jakarta.persistence.Id;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity 
@Table (name = "flat")
public class Flat {
    @Id 
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne (fetch = FetchType.LAZY, optional = false)
    @JoinColumn (name = "building_id", nullable = false)
    private Building building;

    @Column(name = "flat_number", nullable = false, length = 10)
    private String flatNumber;

    @Column(name = "floor_number", nullable = false)
    private int floorNumber;

    @CreationTimestamp 
    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @UpdateTimestamp 
    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    protected Flat() {
        // Protected no-arg constructor for JPA
    }

    public Flat(Building building, String flatNumber, int floorNumber) {
        this.building = building;
        this.flatNumber = flatNumber;
        this.floorNumber = floorNumber;
    }

    public Long getId() {
        return id;
    }

    public Building getBuilding() {
        return building;
    }

    public String getFlatNumber() {
        return flatNumber;
    }

    public int getFloorNumber() {
        return floorNumber;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public void setBuilding(Building building) {
        this.building = building;
    }

    public void setFlatNumber(String flatNumber) {
        this.flatNumber = flatNumber;
    }

    public void setFloorNumber(int floorNumber) {
        this.floorNumber = floorNumber;
    }


}
