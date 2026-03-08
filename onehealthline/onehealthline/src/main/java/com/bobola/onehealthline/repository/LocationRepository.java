package com.bobola.onehealthline.repository;

import com.bobola.onehealthline.model.Location;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * LOCATION REPOSITORY
 * JpaRepository provides: save(), findAll(), findById(), delete(), etc.
 */
@Repository
public interface LocationRepository extends JpaRepository<Location, Long> {

    /**
     * existsBy() METHOD (Requirement #7)
     * Logic: Checks if a location with this province code already exists
     * Spring Data JPA automatically creates: SELECT count(*) > 0 FROM locations WHERE province_code = ?
     */
    boolean existsByProvinceCode(String provinceCode);
}
