package com.zosh.service.impl;

import com.zosh.dto.CategoryDTO;
import com.zosh.dto.SalonDTO;
import com.zosh.dto.ServiceDTO;
import com.zosh.model.ServiceOffering;
import com.zosh.repository.ServiceOfferingRepository;
import com.zosh.service.ServiceOfferingService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ServiceOfferingServiceImpl implements ServiceOfferingService {

    private final ServiceOfferingRepository serviceOfferingRepository;

    @Override
    public ServiceOffering createService(SalonDTO salonDTO, ServiceDTO serviceDTO, CategoryDTO categoryDTO) {
        ServiceOffering serviceOffering = new ServiceOffering();

        serviceOffering.setSalonId(salonDTO.getId());
        serviceOffering.setName(serviceDTO.getName());

        // Null-safe description
        serviceOffering.setDescription(
                serviceDTO.getDescription() != null ? serviceDTO.getDescription() : "No description provided"
        );

        serviceOffering.setImage(serviceDTO.getImage());

        // Null-safe categoryId
        serviceOffering.setCategoryId(categoryDTO != null ? categoryDTO.getId() : serviceDTO.getCategory());

        serviceOffering.setPrice(serviceDTO.getPrice());
        serviceOffering.setDuration(serviceDTO.getDuration());

        return serviceOfferingRepository.save(serviceOffering);
    }

    @Override
    public ServiceOffering updateService(Long serviceId, ServiceOffering service) throws Exception {
        ServiceOffering existingService = serviceOfferingRepository
                .findById(serviceId)
                .orElseThrow(() -> new Exception("Service not exist with id " + serviceId));

        existingService.setName(service.getName());
        existingService.setDescription(
                service.getDescription() != null ? service.getDescription() : existingService.getDescription()
        );
        existingService.setImage(service.getImage());
        existingService.setPrice(service.getPrice());
        existingService.setDuration(service.getDuration());
        existingService.setCategoryId(service.getCategoryId());

        return serviceOfferingRepository.save(existingService);
    }

    @Override
    public Set<ServiceOffering> getAllServiceBySalonId(Long salonId, Long categoryId) {
        Set<ServiceOffering> services = serviceOfferingRepository.findBySalonId(salonId);
        if (categoryId != null) {
            services = services.stream()
                    .filter(service -> service.getCategoryId() != null &&
                            service.getCategoryId().equals(categoryId))
                    .collect(Collectors.toSet());
        }
        return services;
    }

    @Override
    public Set<ServiceOffering> getServicesByIds(Set<Long> ids) {
        return new HashSet<>(serviceOfferingRepository.findAllById(ids));
    }

    @Override
    public ServiceOffering getServiceById(Long id) throws Exception {
        return serviceOfferingRepository.findById(id)
                .orElseThrow(() -> new Exception("Service not exist with id " + id));
    }
}
