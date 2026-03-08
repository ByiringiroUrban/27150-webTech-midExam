package com.bobola.onehealthline.controller;

import com.bobola.onehealthline.model.Profile;
import com.bobola.onehealthline.service.ProfileService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * PROFILE CONTROLLER
 * Demonstrates One-to-One relationship (Requirement #6)
 */
@RestController
@RequestMapping("/api/profiles")
public class ProfileController {

    private final ProfileService profileService;

    public ProfileController(ProfileService profileService) {
        this.profileService = profileService;
    }

    /**
     * CREATE PROFILE FOR USER (One-to-One)
     * POST /api/profiles/user/1
     * 
     * How entities are connected:
     * - Profile has @OneToOne annotation with User
     * - @JoinColumn creates user_id foreign key in profiles table
     * - Each user can have only ONE profile (unique constraint)
     */
    @PostMapping("/user/{userId}")
    public ResponseEntity<Profile> createProfileForUser(
            @PathVariable Long userId,
            @Valid @RequestBody Profile profile) {
        
        Profile saved = profileService.createProfileForUser(userId, profile);
        if (saved != null) {
            return ResponseEntity.ok(saved);
        }
        return ResponseEntity.notFound().build();
    }

    /**
     * GET PROFILE BY USER ID
     * GET /api/profiles/user/1
     */
    @GetMapping("/user/{userId}")
    public ResponseEntity<Profile> getProfileByUserId(@PathVariable Long userId) {
        Profile profile = profileService.getProfileByUserId(userId);
        if (profile != null) {
            return ResponseEntity.ok(profile);
        }
        return ResponseEntity.notFound().build();
    }

    /**
     * CHECK IF PROFILE EXISTS FOR USER
     * GET /api/profiles/exists/user/1
     */
    @GetMapping("/exists/user/{userId}")
    public ResponseEntity<Boolean> checkProfileExists(@PathVariable Long userId) {
        return ResponseEntity.ok(profileService.profileExistsForUser(userId));
    }
}
