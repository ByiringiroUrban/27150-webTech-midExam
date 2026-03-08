package com.bobola.onehealthline.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.HashSet;
import java.util.Set;

/**
 * USER ENTITY
 * Purpose: Stores patient and doctor information
 * Relationships:
 *   - Many-to-One with Location (many users in one location)
 *   - One-to-One with Profile (mapped in Profile entity)
 *   - Many-to-Many with Specialty (doctors have specialties)
 */
@Entity
@Table(name = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Name is required")
    private String name;

    @Column(unique = true)
    @NotBlank(message = "Email is required")
    @Email(message = "Email should be valid")
    private String email;

    @NotBlank(message = "Phone is required")
    private String phone;

    // PATIENT or DOCTOR
    @NotBlank(message = "Role is required (PATIENT or DOCTOR)")
    private String role;

    /**
     * MANY-TO-ONE RELATIONSHIP (Requirement #5)
     * Logic: Many users can be in ONE location
     * The foreign key "location_id" is stored in users table
     */
    @ManyToOne
    @JoinColumn(name = "location_id")
    private Location location;

    /**
     * MANY-TO-MANY RELATIONSHIP (Requirement #4)
     * Logic: A doctor can have MANY specialties, a specialty has MANY doctors
     * Creates a JOIN TABLE called "user_specialties"
     */
    @ManyToMany
    @JoinTable(
        name = "user_specialties",           // join table name
        joinColumns = @JoinColumn(name = "user_id"),        // FK to User
        inverseJoinColumns = @JoinColumn(name = "specialty_id")  // FK to Specialty
    )
    private Set<Specialty> specialties = new HashSet<>();
}
