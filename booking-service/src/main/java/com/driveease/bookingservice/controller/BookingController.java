package com.driveease.bookingservice.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@CrossOrigin(origins = "*")
public class BookingController {

    @GetMapping({"/health", "/actuator/health", "/"})
    public ResponseEntity<Map<String, Object>> health() {
        Map<String, Object> resp = new HashMap<>();
        resp.put("service", "booking-service");
        resp.put("status", "UP");
        resp.put("port", 8083);
        return ResponseEntity.ok(resp);
    }

    @GetMapping({"/api/v1/customer/bookings", "/api/customer/bookings"})
    public ResponseEntity<List<Map<String, Object>>> getCustomerBookings() {
        return ResponseEntity.ok(Collections.emptyList());
    }
}
