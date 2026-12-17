package com.CRM.controller;

import com.CRM.model.Booking;
import com.CRM.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/bookings")
public class BookingController {

    private final BookingService bookingService;

    @Autowired
    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @GetMapping
    public String getAllBookings(Model model) {
        List<Booking> bookings = bookingService.getAllBookings();
        model.addAttribute("bookings", bookings);
        return "bookings";
    }
    @GetMapping("/{id}")
    public String getBookingById(@PathVariable Long id, Model model) {
        Booking booking = bookingService.getBookingById(id);
        model.addAttribute("booking", booking);
        return "booking";
    }

    @GetMapping("/create")
    public String createBooking(Model model) {
        model.addAttribute("booking", new Booking());
        return "create-booking";
    }

    @PostMapping("/create")
    public String createBooking(@ModelAttribute Booking booking) {
        bookingService.createBooking(booking);
        return "redirect:/bookings";
    }

    @GetMapping("/{id}/update")
    public String updateBooking(@PathVariable Long id, Model model) {
        Booking booking = bookingService.getBookingById(id);
        model.addAttribute("booking", booking);
        return "update-booking";
    }

    @PostMapping("/{id}/update")
    public String updateBooking(@PathVariable Long id, @ModelAttribute Booking booking) {
        bookingService.updateBooking(booking);
        return "redirect:/bookings";
    }

    @GetMapping("/{id}/delete")
    public String deleteBooking(@PathVariable Long id) {
        bookingService.deleteBooking(id);
        return "redirect:/bookings";
    }
}

