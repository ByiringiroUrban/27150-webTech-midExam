package com.bobola.onehealthline.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * SPECIALTY ENTITY
 * Purpose: Stores medical specialties (Cardiology, Pediatrics, etc.)
 * 
 * MANY-TO-MANY with User (doctors)
 * The relationship is mapped in User entity using @JoinTable
 */
@Entity
@Table(name = "specialties")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Specialty {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    @NotBlank(message = "Specialty name is required")
    private String name;

    private String description;
}
