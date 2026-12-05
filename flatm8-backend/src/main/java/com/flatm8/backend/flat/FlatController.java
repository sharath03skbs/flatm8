package com.flatm8.backend.flat;

import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.flatm8.backend.flat.FlatDto.CreateFlatRequest;
import com.flatm8.backend.flat.FlatDto.FlatResponse;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/flats")
public class FlatController {
    private final FlatService flatService;

    public FlatController(FlatService flatService) {
        this.flatService = flatService;
    }

    @PostMapping
    public ResponseEntity<FlatResponse> createFlat(@Valid @RequestBody CreateFlatRequest request) {
        FlatResponse response = flatService.create(request);
        return ResponseEntity.created(URI.create("/api/flats/" + response.id())).body(response);
    }

    @GetMapping("/{id}")
    public FlatResponse getFlat(@PathVariable Long id) {
        return flatService.getById(id);
    }

    @GetMapping()
    public List<FlatResponse> listFlatsByBuilding(@RequestParam Long buildingId) {
        return flatService.listByBuilding(buildingId);
    }
}
