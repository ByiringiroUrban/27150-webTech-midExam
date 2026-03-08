package com.bobola.onehealthline.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * PROFILE ENTITY
 * Purpose: Stores additional health details for a user
 * 
 * ONE-TO-ONE RELATIONSHIP (Requirement #6)
 * Logic: Each user has exactly ONE profile, each profile belongs to ONE user
 * The foreign key "user_id" is stored in profiles table
 */
@Entity
@Table(name = "profiles")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Profile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String bloodType;

    private String allergies;

    private String medicalHistory;

    private String emergencyContact;

    /**
     * ONE-TO-ONE RELATIONSHIP
     * @JoinColumn creates "user_id" column in profiles table
     * This connects Profile to exactly one User
     */
    @OneToOne
    @JoinColumn(name = "user_id", unique = true)
    private User user;
}
