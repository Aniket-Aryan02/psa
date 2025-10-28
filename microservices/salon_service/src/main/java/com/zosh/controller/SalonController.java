package com.zosh.controller;

import com.zosh.mapper.SalonMapper;
import com.zosh.model.Salon;
import com.zosh.payload.dto.SalonDTO;
import com.zosh.service.SalonService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/salons")
@RequiredArgsConstructor
public class SalonController {

    private final SalonService salonService;

    @PostMapping
    public ResponseEntity<SalonDTO> createSalon(@RequestBody SalonDTO salonDTO) {
        Salon salon = salonService.createSalon(salonDTO, salonDTO.getOwnerId());
        return ResponseEntity.status(HttpStatus.CREATED).body(SalonMapper.mapToDTO(salon));
    }

    @PutMapping("/{id}")
    public ResponseEntity<SalonDTO> updateSalon(@PathVariable Long id, @RequestBody SalonDTO salonDTO) throws Exception {
        Salon updatedSalon = salonService.updateSalon(salonDTO, id);
        return ResponseEntity.ok(SalonMapper.mapToDTO(updatedSalon));
    }

    @GetMapping
    public ResponseEntity<List<SalonDTO>> getAllSalons() {
        List<SalonDTO> salons = salonService.getAllSalons().stream()
                .map(SalonMapper::mapToDTO)
                .toList();
        return ResponseEntity.ok(salons);
    }

    @GetMapping("/{id}")
    public ResponseEntity<SalonDTO> getSalonById(@PathVariable Long id) throws Exception {
        Salon salon = salonService.getSalonById(id);
        return ResponseEntity.ok(SalonMapper.mapToDTO(salon));
    }

    @GetMapping("/owner/{ownerId}")
    public ResponseEntity<SalonDTO> getSalonByOwnerId(@PathVariable Long ownerId) {
        Salon salon = salonService.getSalonByOwnerId(ownerId);
        return ResponseEntity.ok(SalonMapper.mapToDTO(salon));
    }

    @GetMapping("/search")
    public ResponseEntity<List<SalonDTO>> searchSalon(@RequestParam String city) {
        List<SalonDTO> salons = salonService.searchSalonByCity(city).stream()
                .map(SalonMapper::mapToDTO)
                .toList();
        return ResponseEntity.ok(salons);
    }
}
