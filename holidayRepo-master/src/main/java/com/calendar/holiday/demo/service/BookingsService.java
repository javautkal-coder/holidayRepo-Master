package com.calendar.holiday.demo.service;

import com.calendar.holiday.demo.model.Bookings;
import com.calendar.holiday.demo.repository.BookingsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookingsService {

    @Autowired
    private BookingsRepository bookingsRepository;

    public List<Bookings> getAllBookings() {
        return bookingsRepository.findAll();
    }

    public Optional<Bookings> getBookingById(Long id) {
        return bookingsRepository.findById(id);
    }

    public Bookings saveBooking(Bookings booking) {
        return bookingsRepository.save(booking);
    }

    public Optional<Bookings> updateBooking(Long id, Bookings booking) {
        return bookingsRepository.findById(id).map(existingBooking -> {
            booking.setBookingId(existingBooking.getBookingId());
            return bookingsRepository.save(booking);
        });
    }

    public boolean deleteBooking(Long id) {
        if (bookingsRepository.existsById(id)) {
            bookingsRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
