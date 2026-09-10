package com.nivedhitha.fleetpulse.service;

import com.nivedhitha.fleetpulse.dto.VehicleDTO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VehicleService {

    public List<VehicleDTO> getAllVehicles() {

        return List.of(
                new VehicleDTO(
                        "TN38AB1234",
                        "Tata",
                        "Prima",
                        "ACTIVE"
                ),
                new VehicleDTO(
                        "KA01MH9876",
                        "Ashok Leyland",
                        "AVTR",
                        "IDLE"
                ),
                new VehicleDTO(
                        "MH12XY4567",
                        "Mahindra",
                        "Blazo X",
                        "MAINTENANCE"
                )
        );
    }
    public VehicleDTO createVehicle(VehicleDTO vehicle) {
    return vehicle;
    }
}
