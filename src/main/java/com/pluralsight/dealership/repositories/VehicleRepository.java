package com.pluralsight.dealership.repositories;

import com.pluralsight.dealership.models.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VehicleRepository extends JpaRepository<Vehicle, Integer> {

    List<Vehicle> findByMakeIgnoreCase(String make);
}