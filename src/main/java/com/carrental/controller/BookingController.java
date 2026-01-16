package com.carrental.controller;

import com.carrental.model.Booking;
import com.carrental.service.BookingService;
import com.carrental.service.CarService;
import com.carrental.service.UserService;
import org.springframework.security.core.Authentication;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class BookingController {
	private UserService userService;
    @Autowired
    private BookingService bookingService;
    @Autowired
    private CarService carService;

    @GetMapping("/book")
    public String showBookingForm(@RequestParam("carId") Long carId, Model model) {
        Booking booking = new Booking();
        booking.setCar(carService.getAvailableCars().stream()
            .filter(car -> car.getId().equals(carId))
            .findFirst().orElse(null));
        model.addAttribute("booking", booking);
        return "booking";
    }

    @PostMapping("/book")
    public String bookCar(Booking booking, Authentication authentication) {
        booking.setUser(userService.findByUsername(authentication.getName()));
        bookingService.bookCar(booking);
        return "redirect:/cars";
    }
}