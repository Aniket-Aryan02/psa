package com.zosh.mapper;

import com.zosh.model.Salon;
import com.zosh.payload.dto.SalonDTO;
import java.util.Collections;

public class SalonMapper {

    public static SalonDTO mapToDTO(Salon salon) {
        SalonDTO dto = new SalonDTO();
        dto.setId(salon.getId());
        dto.setName(salon.getName());
        dto.setAddress(salon.getAddress());
        dto.setCity(salon.getCity());
        dto.setEmail(salon.getEmail());
        dto.setPhoneNumber(salon.getPhoneNumber());
        dto.setOwnerId(salon.getOwnerId());
        dto.setOpenTime(salon.getOpenTime());
        dto.setCloseTime(salon.getCloseTime());

        // images null check
        dto.setImages(salon.getImages() != null ? salon.getImages() : Collections.emptyList());

        return dto;
    }
}
