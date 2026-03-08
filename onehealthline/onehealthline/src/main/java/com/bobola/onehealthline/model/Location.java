package com.bobola.onehealthline.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * LOCATION ENTITY
 * Purpose: Stores location/province information
 * Used for: Filtering users by province (requirement #8)
 */
@Entity
@Table(name = "locations")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Location {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Province code like "KG" for Kigali
    @Column(name = "province_code", unique = true)
    @NotBlank(message = "Province code is required")
    private String provinceCode;

    // Full province name like "Kigali City"
    @Column(name = "province_name")
    @NotBlank(message = "Province name is required")
    private String provinceName;

    // District name
    private String district;

    // Sector name
    private String sector;

    // Cell name
    private String cell;

    // Village name
    private String village;
}
