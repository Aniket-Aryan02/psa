package com.zosh.mapper;

import com.zosh.dto.BookingDTO;
import com.zosh.model.Booking;

/**
 * ✅ BookingMapper converts between Booking entity and BookingDTO.
 * ❌ Earlier mistake: `return BookingDTO;` — returned class name, not object.
 * ✅ Fix: Return `bookingDTO` object instead.
 */
public class BookingMapper {

    public static BookingDTO toDTO(Booking booking) {
        BookingDTO bookingDTO = new BookingDTO();
        bookingDTO.setId(booking.getId());
        bookingDTO.setCustomerId(booking.getCustomerId());
        bookingDTO.setSalonId(booking.getSalonId());
        bookingDTO.setStartTime(booking.getStartTime());
        bookingDTO.setEndTime(booking.getEndTime());
        bookingDTO.setServiceIds(booking.getServiceIds());
        bookingDTO.setStatus(booking.getStatus());
        bookingDTO.setTotalPrice(booking.getTotalPrice());

        return bookingDTO; // ✅ Corrected line
    }

    // Optional reverse mapping if needed
    public static Booking toEntity(BookingDTO dto) {
        Booking booking = new Booking();
        booking.setId(dto.getId());
        booking.setCustomerId(dto.getCustomerId());
        booking.setSalonId(dto.getSalonId());
        booking.setStartTime(dto.getStartTime());
        booking.setEndTime(dto.getEndTime());
        booking.setServiceIds(dto.getServiceIds());
        booking.setStatus(dto.getStatus());
        booking.setTotalPrice(dto.getTotalPrice());
        return booking;
    }
}
