package com.CRM.service;

import com.CRM.model.Booking;
import com.CRM.repository.BookingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;

    @Autowired
    public BookingService(BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }

    public Booking createBooking(Booking booking) {
        return bookingRepository.save(booking);
    }

    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    public Booking getBookingById(Long id) {
        return bookingRepository.findById(id).orElse(null);
    }
    public Booking updateBooking(Booking booking) {
        Booking existingBooking = getBookingById(booking.getId());
        if (existingBooking != null) {
            existingBooking.setCar(booking.getCar());
            existingBooking.setUser(booking.getUser());
            existingBooking.setPayment(booking.getPayment());
            existingBooking.setStartDate(booking.getStartDate());
            existingBooking.setEndDate(booking.getEndDate());
            existingBooking.setStatus(booking.getStatus());
            existingBooking.setTotalPrice(booking.getTotalPrice());
            return bookingRepository.save(existingBooking);
        }
        return null;
    }

    public void deleteBooking(Long id) {
        bookingRepository.deleteById(id);
    }
}



