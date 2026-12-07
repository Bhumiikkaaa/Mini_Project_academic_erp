package com.erp.backend.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "specialisation")
@Getter
@Setter
public class Specialisation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "specialisation_id")
    private Integer id;

    private String code;

    private String name;

    private String description;

    private Integer year;

    // a student must cross this many credits in this specialisation (20 as per the use case)
    @Column(name = "credits_required")
    private Integer creditsRequired;
}
