package com.pluralsight.dealership.dto;

import java.math.BigDecimal;

public record VehicleSearchParams(
        String make,
        String model,
        BigDecimal minPrice,
        BigDecimal maxPrice
) {
}