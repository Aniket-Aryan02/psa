package com.zosh.repository;

import com.zosh.model.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {
    List<Booking> findByCustomerId(Long customerId);
    List<Booking> findBySalonId(Long salonId);

    // ✅ changed: date replaced with LocalDateTime range
    List<Booking> findBySalonIdAndStartTimeBetween(Long salonId, LocalDateTime start, LocalDateTime end);
}
