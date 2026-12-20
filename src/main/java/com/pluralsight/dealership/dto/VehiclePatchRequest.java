package com.pluralsight.dealership.dto;

import com.pluralsight.dealership.models.VehicleType;

import java.math.BigDecimal;

public record VehiclePatchRequest(
        String vin,
        Integer year,
        String make,
        String model,
        String color,
        VehicleType vehicleType,
        Integer odometer,
        BigDecimal price
) {
}