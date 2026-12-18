package com.pluralsight.dealership.services;

import com.pluralsight.dealership.models.Vehicle;
import com.pluralsight.dealership.repositories.VehicleRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VehicleService {

    private final VehicleRepository vehicleRepository;

    public VehicleService(VehicleRepository vehicleRepository) {
        this.vehicleRepository = vehicleRepository;
    }

    public List<Vehicle> getAllVehicles(String make) {
        if (make == null || make.isBlank()) {
            return vehicleRepository.findAll();
        }

        return vehicleRepository.findByMakeIgnoreCase(make.trim());
    }
}