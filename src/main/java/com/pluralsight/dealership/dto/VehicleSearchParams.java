package com.pluralsight.dealership.dto;

import com.pluralsight.dealership.models.VehicleType;

import java.math.BigDecimal;

public record VehicleSearchParams(
        String make,
        String model,
        BigDecimal minPrice,
        BigDecimal maxPrice,
        VehicleType vehicleType,
        VehicleType type,
        Integer minYear,
        Integer maxYear,
        String color,
        Integer minMiles,
        Integer maxMiles
) {
}