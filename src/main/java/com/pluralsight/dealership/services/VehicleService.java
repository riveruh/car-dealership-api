package com.pluralsight.dealership.services;

import com.pluralsight.dealership.dto.VehicleSearchParams;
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

    public List<Vehicle> search(VehicleSearchParams params) {
        return vehicleRepository.search(
                cleanFilter(params.make()),
                cleanFilter(params.model())
        );
    }

    private String cleanFilter(String value) {
        if (value == null || value.isBlank()) {
            return null;
        }
        return value.trim();
    }
}