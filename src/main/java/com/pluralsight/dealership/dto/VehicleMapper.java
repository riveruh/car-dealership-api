package com.pluralsight.dealership.dto;

import com.pluralsight.dealership.models.Vehicle;

public final class VehicleMapper {

    private VehicleMapper() {
    }

    public static Vehicle toEntity(VehicleRequest request) {
        Vehicle vehicle = new Vehicle();
        applyUpdate(vehicle, request);
        return vehicle;
    }

    public static void applyUpdate(Vehicle vehicle, VehicleRequest request) {
        vehicle.setVin(request.vin());
        vehicle.setYear(request.year());
        vehicle.setMake(request.make());
        vehicle.setModel(request.model());
        vehicle.setColor(request.color());
        vehicle.setVehicleType(request.vehicleType());
        vehicle.setOdometer(request.odometer());
        vehicle.setPrice(request.price());
    }

    public static VehicleResponse toResponse(Vehicle vehicle) {
        return new VehicleResponse(
                vehicle.getId(),
                vehicle.getVin(),
                vehicle.getYear(),
                vehicle.getMake(),
                vehicle.getModel(),
                vehicle.getColor(),
                vehicle.getVehicleType(),
                vehicle.getOdometer(),
                vehicle.getPrice()
        );
    }
}