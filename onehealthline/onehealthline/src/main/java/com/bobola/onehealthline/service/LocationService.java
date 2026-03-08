package com.bobola.onehealthline.service;

import com.bobola.onehealthline.model.Location;
import com.bobola.onehealthline.repository.LocationRepository;
import org.springframework.stereotype.Service;
import java.util.List;

/**
 * LOCATION SERVICE
 * Contains business logic for Location operations
 * 
 * SAVING LOCATION (Requirement #2)
 * The service layer handles how data is stored
 */
@Service
public class LocationService {

    private final LocationRepository locationRepository;

    // Constructor injection (recommended way)
    public LocationService(LocationRepository locationRepository) {
        this.locationRepository = locationRepository;
    }

    /**
     * SAVE LOCATION (Requirement #2)
     * Logic: Takes location data and saves to database
     * The repository.save() method either INSERT (new) or UPDATE (existing)
     */
    public Location saveLocation(Location location) {
        return locationRepository.save(location);
    }

    public List<Location> getAllLocations() {
        return locationRepository.findAll();
    }

    public Location getLocationById(Long id) {
        return locationRepository.findById(id).orElse(null);
    }

    /**
     * existsBy() usage example
     */
    public boolean locationExistsByProvinceCode(String provinceCode) {
        return locationRepository.existsByProvinceCode(provinceCode);
    }
}
