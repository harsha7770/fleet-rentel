package com.driveease.vehicleservice.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@CrossOrigin(origins = "*")
public class VehicleController {

    @GetMapping({"/health", "/actuator/health", "/"})
    public ResponseEntity<Map<String, Object>> health() {
        Map<String, Object> resp = new HashMap<>();
        resp.put("service", "vehicle-service");
        resp.put("status", "UP");
        resp.put("port", 8082);
        return ResponseEntity.ok(resp);
    }

    @GetMapping({"/api/v1/vehicles", "/api/vehicles"})
    public ResponseEntity<List<Map<String, Object>>> getVehicles() {
        List<Map<String, Object>> list = new ArrayList<>();
        Map<String, Object> car = new HashMap<>();
        car.put("id", "veh-101");
        car.put("make", "Tesla");
        car.put("model", "Model 3");
        car.put("dailyRate", 4500.00);
        car.put("status", "AVAILABLE");
        list.add(car);
        return ResponseEntity.ok(list);
    }
}
