package com.zosh.controller;

import com.zosh.model.ServiceOffering;
import com.zosh.service.ServiceOfferingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RestController
@RequestMapping("/api/service-offering")
@RequiredArgsConstructor
public class ServiceOfferingController {

    private  final ServiceOfferingService serviceOfferingService;

    @GetMapping("/salon/{salonId}")
    public ResponseEntity<Set<ServiceOffering>> getServicesBysalonId(
            @PathVariable Long salonId,
            @RequestParam(required = false) Long categoryId
    ){
Set<ServiceOffering> serviceOfferings=serviceOfferingService
        .getAllServiceBySalonId(salonId, categoryId);

        return ResponseEntity.ok(serviceOfferings);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ServiceOffering> getServicesById(
            @PathVariable Long id
    ) throws Exception {
        ServiceOffering serviceOfferings=serviceOfferingService
                .getServiceById(id);

        return ResponseEntity.ok(serviceOfferings);
    }

    @GetMapping("/list/{ids}")
    public ResponseEntity<Set<ServiceOffering>> getServicesByIds(
            @PathVariable Set<Long> ids   // ✅ ye sahi hai — Spring "1,2,3" ko Set<Long> me convert karega
    ) throws Exception {

        // ❌ Problem 1: Tumhara Service layer me method ka naam "getServiceIds" tha,
        //     lekin yahan tum "getServicesByIds" call kar rahe the — method exist hi nahi karta tha.
        // ✅ Fix: Service layer me method ka naam bhi "getServicesByIds" kar diya gaya hai.

        Set<ServiceOffering> serviceOfferings = serviceOfferingService.getServicesByIds(ids);

        // ✅ Ab ye line sahi hai — service layer se Set<ServiceOffering> mil raha hai
        return ResponseEntity.ok(serviceOfferings);
    }


}
