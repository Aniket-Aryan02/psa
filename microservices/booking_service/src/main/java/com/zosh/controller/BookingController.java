package com.zosh.controller;

import com.zosh.domain.BookingStatus;
import com.zosh.dto.*;
import com.zosh.model.Booking;
import com.zosh.mapper.BookingMapper;
import com.zosh.model.SalonReport;
import com.zosh.service.BookingService;
import com.zosh.service.Impl.BookingServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/bookings")
@RequiredArgsConstructor
public class BookingController {

    private final BookingService bookingService;

    // ✅ Create Booking
    @PostMapping
    public ResponseEntity<Booking> createBooking(
            @RequestParam Long salonId,
            @RequestBody BookingRequest bookingRequest
    ) throws Exception {

        // Mock user
        UserDTO user = new UserDTO();
        user.setId(1L);

        // Mock salon hours
        SalonDTO salon = new SalonDTO();
        salon.setId(salonId);
        salon.setOpenTime(bookingRequest.getStartTime().toLocalTime().withHour(9));   // 9 AM
        salon.setCloseTime(bookingRequest.getStartTime().toLocalTime().withHour(21)); // 9 PM

        // Mock service list
        Set<ServiceDTO> serviceDTOSet = bookingRequest.getServiceIds().stream().map(id -> {
            ServiceDTO serviceDTO = new ServiceDTO();
            serviceDTO.setId(id);
            serviceDTO.setDuration(45);  // example duration
            serviceDTO.setPrice(399);    // example price
            serviceDTO.setName("Service " + id);
            return serviceDTO;
        }).collect(Collectors.toSet());

        Booking booking = bookingService.createBooking(bookingRequest, user, salon, serviceDTOSet);
        return ResponseEntity.ok(booking);
    }

    // ✅ Get bookings by customer
    @GetMapping("/customer")
    public ResponseEntity<Set<BookingDTO>> getBookingsByCustomer() {
        List<Booking> bookings = bookingService.getBookingsByCustomer(1L);
        return ResponseEntity.ok(bookings.stream().map(BookingMapper::toDTO).collect(Collectors.toSet()));
    }

    // ✅ Get bookings by salon
    @GetMapping("/salon")
    public ResponseEntity<Set<BookingDTO>> getBookingsBySalon() {
        List<Booking> bookings = bookingService.getBookingsBySalon(1L);
        return ResponseEntity.ok(bookings.stream().map(BookingMapper::toDTO).collect(Collectors.toSet()));
    }

    // ✅ Update booking status
    @PutMapping("/{bookingId}/status")
    public ResponseEntity<BookingDTO> updateBookingStatus(
            @PathVariable Long bookingId,
            @RequestParam BookingStatus status
    ) throws Exception {
        Booking booking = bookingService.updateBooking(bookingId, status);
        return ResponseEntity.ok(BookingMapper.toDTO(booking));
    }
    // ✅ Get booking by ID
    @GetMapping("/{bookingId}")
    public ResponseEntity<BookingDTO> getBookingById(@PathVariable Long bookingId) throws Exception {
        Booking booking = bookingService.getBookingById(bookingId);
        return ResponseEntity.ok(BookingMapper.toDTO(booking));
    }

}
