package com.bobola.onehealthline.repository;

import com.bobola.onehealthline.model.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

/**
 * USER REPOSITORY
 * Contains custom queries for finding users by province
 */
@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    /**
     * existsBy() METHOD (Requirement #7)
     * Checks if user with email already exists
     * Useful to prevent duplicate registrations
     */
    boolean existsByEmail(String email);

    /**
     * FIND USERS BY PROVINCE CODE (Requirement #8)
     * Logic: location.provinceCode means we navigate from User -> Location -> provinceCode
     * Spring Data JPA creates: SELECT * FROM users u JOIN locations l ON u.location_id = l.id WHERE l.province_code = ?
     */
    List<User> findByLocationProvinceCode(String provinceCode);

    /**
     * FIND USERS BY PROVINCE NAME (Requirement #8)
     * Same logic, but searches by province name instead
     */
    List<User> findByLocationProvinceName(String provinceName);

    /**
     * PAGINATION SUPPORT (Requirement #3)
     * Pageable parameter enables pagination
     * Returns Page object with: content, totalPages, totalElements, etc.
     */
    Page<User> findAll(Pageable pageable);

    /**
     * Find users by role with pagination
     * Example: find all DOCTORS or all PATIENTS
     */
    Page<User> findByRole(String role, Pageable pageable);
}
