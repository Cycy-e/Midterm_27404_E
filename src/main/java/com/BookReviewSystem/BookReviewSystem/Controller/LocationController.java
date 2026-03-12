
package com.BookReviewSystem.BookReviewSystem.Controller;

import com.BookReviewSystem.BookReviewSystem.Entity.Location;
import com.BookReviewSystem.BookReviewSystem.Repository.LocationRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/locations")
public class LocationController {

    private final LocationRepository locationRepository;

    public LocationController(LocationRepository locationRepository) {
        this.locationRepository = locationRepository;
    }

    @PostMapping
    public ResponseEntity<Location> createLocation(
            @RequestBody Location location) {
        return ResponseEntity.ok(locationRepository.save(location));
    }

    @GetMapping
    public ResponseEntity<List<Location>> getAllLocations() {
        return ResponseEntity.ok(locationRepository.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Location> getLocation(
            @PathVariable Long id) {
        return ResponseEntity.ok(locationRepository.findById(id)
            .orElseThrow(() -> new RuntimeException(
                "Location not found")));
    }
}