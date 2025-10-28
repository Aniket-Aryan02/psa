package com.zosh.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "service_offerings")
public class ServiceOffering {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long salonId;

    private String name;

    @Column(columnDefinition = "TEXT")
    private String description;

    private double price;    // double fine
    private int duration;    // int fine

    private Long categoryId; // must be Long, not primitive long

    private String image;
}
