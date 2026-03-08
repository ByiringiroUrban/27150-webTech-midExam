package com.bobola.onehealthline.repository;

import com.bobola.onehealthline.model.Profile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

/**
 * PROFILE REPOSITORY
 */
@Repository
public interface ProfileRepository extends JpaRepository<Profile, Long> {

    /**
     * Find profile by user ID (One-to-One relationship)
     */
    Optional<Profile> findByUserId(Long userId);

    /**
     * existsBy() - Check if profile exists for a user
     */
    boolean existsByUserId(Long userId);
}
