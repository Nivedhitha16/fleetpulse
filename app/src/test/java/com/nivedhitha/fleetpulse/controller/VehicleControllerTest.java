package com.nivedhitha.fleetpulse.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


@SpringBootTest
@AutoConfigureMockMvc
class VehicleControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldGetAllVehicles() throws Exception {

        mockMvc.perform(get("/api/v1/vehicles"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(3))
                .andExpect(jsonPath("$[0].vehicleId").value("TN38AB1234"));
    }

    @Test
    void shouldCreateVehicle() throws Exception {

        String vehicleJson = """
                {
                    "vehicleId": "TN38CD5678",
                    "manufacturer": "Tata",
                    "model": "Signa",
                    "status": "ACTIVE"
                }
                """;

        mockMvc.perform(post("/api/v1/vehicles")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(vehicleJson))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.vehicleId").value("TN38CD5678"))
                .andExpect(jsonPath("$.manufacturer").value("Tata"));
    }

    @Test
    void shouldRejectInvalidVehicle() throws Exception {

        String invalidVehicleJson = """
                {
                    "vehicleId": "",
                    "manufacturer": "",
                    "model": "",
                    "status": ""
                }
                """;

        mockMvc.perform(post("/api/v1/vehicles")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(invalidVehicleJson))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("Validation failed"))
                .andExpect(jsonPath("$.errors.vehicleId")
                        .value("Vehicle ID is required"));
    }
}
