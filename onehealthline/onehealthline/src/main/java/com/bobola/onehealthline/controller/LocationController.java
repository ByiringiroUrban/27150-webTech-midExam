package com.bobola.onehealthline.controller;

import com.bobola.onehealthline.model.Location;
import com.bobola.onehealthline.service.LocationService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * LOCATION CONTROLLER
 * REST API endpoints for Location operations
 * 
 * @RestController = This class handles HTTP requests
 * @RequestMapping = Base URL path for all endpoints
 */
@RestController
@RequestMapping("/api/locations")
public class LocationController {

    private final LocationService locationService;

    public LocationController(LocationService locationService) {
        this.locationService = locationService;
    }

    /**
     * SAVE LOCATION (Requirement #2)
     * POST /api/locations
     * 
     * How data is stored:
     * 1. Client sends JSON data in request body
     * 2. @RequestBody converts JSON to Location object
     * 3. Service calls repository.save() which runs INSERT SQL
     */
    @PostMapping
    public ResponseEntity<Location> createLocation(@Valid @RequestBody Location location) {
        Location saved = locationService.saveLocation(location);
        return ResponseEntity.ok(saved);
    }

    /**
     * GET all locations
     * GET /api/locations
     */
    @GetMapping
    public ResponseEntity<List<Location>> getAllLocations() {
        return ResponseEntity.ok(locationService.getAllLocations());
    }

    /**
     * GET location by ID
     * GET /api/locations/1
     */
    @GetMapping("/{id}")
    public ResponseEntity<Location> getLocationById(@PathVariable Long id) {
        Location location = locationService.getLocationById(id);
        if (location != null) {
            return ResponseEntity.ok(location);
        }
        return ResponseEntity.notFound().build();
    }

    /**
     * existsBy() example endpoint (Requirement #7)
     * GET /api/locations/exists/KG
     */
    @GetMapping("/exists/{provinceCode}")
    public ResponseEntity<Boolean> checkProvinceCodeExists(@PathVariable String provinceCode) {
        return ResponseEntity.ok(locationService.locationExistsByProvinceCode(provinceCode));
    }
}
