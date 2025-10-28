package com.zosh.service;

import com.zosh.model.Salon;
import com.zosh.payload.dto.SalonDTO;
import java.util.List;

public interface SalonService {

    Salon createSalon(SalonDTO salonDTO, Long ownerId);
    Salon updateSalon(SalonDTO salonDTO, Long salonId) throws Exception;
    List<Salon> getAllSalons();
    Salon getSalonById(Long salonId) throws Exception;
    Salon getSalonByOwnerId(Long ownerId);
    List<Salon> searchSalonByCity(String city);
}
