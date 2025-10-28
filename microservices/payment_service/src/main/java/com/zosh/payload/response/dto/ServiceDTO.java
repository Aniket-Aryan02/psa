package com.zosh.payload.response.dto;

import lombok.Data;

@Data
public class ServiceDTO {

    private Long id;
    private String name;
    private String description;
    private double price; // double fine
    private int duration;  // int fine
    private Long salonId;  // optional
    private Long category; // optional, categoryId
    private String image;
}
