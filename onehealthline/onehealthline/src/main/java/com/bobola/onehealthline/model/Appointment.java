package com.bobola.onehealthline.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

/**
 * APPOINTMENT ENTITY
 * Purpose: Stores appointment bookings between patients and doctors
 * 
 * ONE-TO-MANY RELATIONSHIP (Requirement #5)
 * Logic: One patient can have MANY appointments
 *        One doctor can have MANY appointments
 * Both are Many-to-One from Appointment's perspective
 */
@Entity
@Table(name = "appointments")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Appointment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime appointmentDate;

    // PENDING, CONFIRMED, COMPLETED, CANCELLED
    private String status;

    private String notes;

    /**
     * MANY-TO-ONE: Many appointments belong to ONE patient
     */
    @ManyToOne
    @JoinColumn(name = "patient_id")
    private User patient;

    /**
     * MANY-TO-ONE: Many appointments belong to ONE doctor
     */
    @ManyToOne
    @JoinColumn(name = "doctor_id")
    private User doctor;
}
