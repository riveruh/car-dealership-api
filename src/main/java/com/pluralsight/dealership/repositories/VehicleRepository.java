package com.pluralsight.dealership.repositories;

import com.pluralsight.dealership.models.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface VehicleRepository extends JpaRepository<Vehicle, Integer> {

    @Query("""
            select v from Vehicle v
            where (:make is null or lower(v.make) = lower(:make))
              and (:model is null or lower(v.model) = lower(:model))
            """)
    List<Vehicle> search(@Param("make") String make,
                         @Param("model") String model);
}