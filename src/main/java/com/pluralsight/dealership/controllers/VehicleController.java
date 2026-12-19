package com.pluralsight.dealership.controllers;

import com.pluralsight.dealership.dto.VehicleSearchParams;
import com.pluralsight.dealership.models.Vehicle;
import com.pluralsight.dealership.services.VehicleService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/vehicles")
public class VehicleController {

    private final VehicleService vehicleService;

    public VehicleController(VehicleService vehicleService) {
        this.vehicleService = vehicleService;
    }

    @GetMapping
    public List<Vehicle> getAllVehicles(@ModelAttribute VehicleSearchParams params) {
        return vehicleService.search(params);
    }
}