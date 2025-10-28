package com.zosh.service.Impl;

import com.zosh.model.Salon;
import com.zosh.payload.dto.SalonDTO;
import com.zosh.repository.SalonRepository;
import com.zosh.service.SalonService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SalonServiceImpl implements SalonService {

    private final SalonRepository salonRepository;

    @Override
    public Salon createSalon(SalonDTO dto, Long ownerId) {
        Salon salon = new Salon();
        salon.setName(dto.getName());
        salon.setAddress(dto.getAddress());
        salon.setCity(dto.getCity());
        salon.setEmail(dto.getEmail());
        salon.setPhoneNumber(dto.getPhoneNumber());
        salon.setOpenTime(dto.getOpenTime());
        salon.setCloseTime(dto.getCloseTime());
        salon.setOwnerId(ownerId);
        salon.setImages(dto.getImages() != null ? dto.getImages() : List.of());
        return salonRepository.save(salon);
    }

    @Override
    public Salon updateSalon(SalonDTO dto, Long salonId) throws Exception {
        Salon salon = salonRepository.findById(salonId)
                .orElseThrow(() -> new Exception("Salon not found"));

        salon.setName(dto.getName());
        salon.setAddress(dto.getAddress());
        salon.setCity(dto.getCity());
        salon.setEmail(dto.getEmail());
        salon.setPhoneNumber(dto.getPhoneNumber());
        salon.setOpenTime(dto.getOpenTime());
        salon.setCloseTime(dto.getCloseTime());
        salon.setImages(dto.getImages() != null ? dto.getImages() : List.of());

        return salonRepository.save(salon);
    }

    @Override
    public List<Salon> getAllSalons() {
        return salonRepository.findAll();
    }

    @Override
    public Salon getSalonById(Long salonId) throws Exception {
        return salonRepository.findById(salonId)
                .orElseThrow(() -> new Exception("Salon not found"));
    }

    @Override
    public Salon getSalonByOwnerId(Long ownerId) {
        return salonRepository.findByOwnerId(ownerId);
    }

    @Override
    public List<Salon> searchSalonByCity(String city) {
        return salonRepository.searchSalon(city);
    }
}
