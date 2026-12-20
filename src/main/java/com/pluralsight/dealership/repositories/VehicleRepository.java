package com.pluralsight.dealership.repositories;

import com.pluralsight.dealership.models.Vehicle;
import com.pluralsight.dealership.models.VehicleType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.util.List;

public interface VehicleRepository extends JpaRepository<Vehicle, Long> {

    @Query("""
            select v from Vehicle v
            where (:make is null or lower(v.make) = lower(:make))
              and (:model is null or lower(v.model) = lower(:model))
              and (:minPrice is null or v.price >= :minPrice)
              and (:maxPrice is null or v.price <= :maxPrice)
              and (:vehicleType is null or v.vehicleType = :vehicleType)
              and (:minYear is null or v.year >= :minYear)
              and (:maxYear is null or v.year <= :maxYear)
              and (:color is null or lower(v.color) = lower(:color))
              and (:minMiles is null or v.odometer >= :minMiles)
              and (:maxMiles is null or v.odometer <= :maxMiles)
            """)
    List<Vehicle> search(
            @Param("make") String make,
            @Param("model") String model,
            @Param("minPrice") BigDecimal minPrice,
            @Param("maxPrice") BigDecimal maxPrice,
            @Param("vehicleType") VehicleType vehicleType,
            @Param("minYear") Integer minYear,
            @Param("maxYear") Integer maxYear,
            @Param("color") String color,
            @Param("minMiles") Integer minMiles,
            @Param("maxMiles") Integer maxMiles
    );
}