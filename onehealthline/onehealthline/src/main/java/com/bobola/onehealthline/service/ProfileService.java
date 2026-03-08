package com.bobola.onehealthline.service;

import com.bobola.onehealthline.model.Profile;
import com.bobola.onehealthline.model.User;
import com.bobola.onehealthline.repository.ProfileRepository;
import com.bobola.onehealthline.repository.UserRepository;
import org.springframework.stereotype.Service;

/**
 * PROFILE SERVICE
 * Handles One-to-One relationship between User and Profile
 */
@Service
public class ProfileService {

    private final ProfileRepository profileRepository;
    private final UserRepository userRepository;

    public ProfileService(ProfileRepository profileRepository, UserRepository userRepository) {
        this.profileRepository = profileRepository;
        this.userRepository = userRepository;
    }

    /**
     * CREATE PROFILE FOR USER (One-to-One)
     * Logic: Links the profile to a specific user
     */
    public Profile createProfileForUser(Long userId, Profile profile) {
        User user = userRepository.findById(userId).orElse(null);
        if (user != null) {
            profile.setUser(user);
            return profileRepository.save(profile);
        }
        return null;
    }

    public Profile getProfileByUserId(Long userId) {
        return profileRepository.findByUserId(userId).orElse(null);
    }

    public boolean profileExistsForUser(Long userId) {
        return profileRepository.existsByUserId(userId);
    }
}
