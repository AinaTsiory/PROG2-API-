package com.example.hotelbooking.controller;

import com.example.hotelbooking.model.Booking;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/booking")
public class BookingController {

    private final List<Booking> bookings = new ArrayList<>();

    @GetMapping
    public List<Booking> getAllBookings() {
        return bookings;
    }

    @PostMapping
    public ResponseEntity<?> createBooking(@RequestBody Booking newBooking) {

        if (newBooking.getRoomNumber() < 1 || newBooking.getRoomNumber() > 9) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Erreur : les numéros de chambres doivent être compris entre 1 et 9.");
        }

        for (Booking b : bookings) {
            if (b.getRoomNumber() == newBooking.getRoomNumber()
                    && b.getDate().equals(newBooking.getDate())) {
                return ResponseEntity.status(HttpStatus.CONFLICT)
                        .body("La chambre " + newBooking.getRoomNumber() + " est déjà réservée pour le "
                                + newBooking.getDate());
            }
        }

        bookings.add(newBooking);
        return ResponseEntity.ok(bookings);
    }
}