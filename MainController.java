package com.example.busbooking.controller;

import com.example.busbooking.model.*;
import com.example.busbooking.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class MainController {
    @Autowired private UserRepository userRepo;
    @Autowired private BusRepository busRepo;
    @Autowired private BookingRepository bookingRepo;

    @GetMapping("/") public String home() { return "index"; }

    @GetMapping("/login") public String loginPage() { return "login"; }

    @PostMapping("/login")
    public String login(@RequestParam String email, @RequestParam String password, Model model) {
        User user = userRepo.findByEmail(email);
        if (user != null && user.getPassword().equals(password)) {
            model.addAttribute("user", user);
            model.addAttribute("buses", busRepo.findAll());
            return "search";
        }
        return "redirect:/login?error";
    }

    @PostMapping("/register") public String register(User user) {
        userRepo.save(user);
        return "redirect:/login";
    }

    @PostMapping("/book")
    public String bookTicket(@RequestParam Long userId, @RequestParam Long busId, Model model) {
        User user = userRepo.findById(userId).orElse(null);
        Bus bus = busRepo.findById(busId).orElse(null);
        if (user != null && bus != null) {
            Booking booking = new Booking();
            booking.setUser(user);
            booking.setBus(bus);
            bookingRepo.save(booking);
        }
        model.addAttribute("bookings", bookingRepo.findByUser(user));
        return "bookings";
    }

    @GetMapping("/admin") public String adminPage(Model model) {
        model.addAttribute("buses", busRepo.findAll());
        return "admin";
    }

    @PostMapping("/admin/addBus") public String addBus(@ModelAttribute Bus bus) {
        busRepo.save(bus);
        return "redirect:/admin";
    }
}
