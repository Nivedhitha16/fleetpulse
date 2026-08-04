package com.nivedhitha.fleetpulse.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/vehicles")
public class VehicleController {

    @GetMapping
    public String getVehicles() {
        return "FleetPulse Vehicle API is running!";
    }
}
