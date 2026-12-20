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

    public static void applyPatch(Vehicle vehicle, VehiclePatchRequest patch) {
        if (patch.vin() != null) {
            vehicle.setVin(patch.vin());
        }
        if (patch.year() != null) {
            vehicle.setYear(patch.year());
        }
        if (patch.make() != null) {
            vehicle.setMake(patch.make());
        }
        if (patch.model() != null) {
            vehicle.setModel(patch.model());
        }
        if (patch.color() != null) {
            vehicle.setColor(patch.color());
        }
        if (patch.vehicleType() != null) {
            vehicle.setVehicleType(patch.vehicleType());
        }
        if (patch.odometer() != null) {
            vehicle.setOdometer(patch.odometer());
        }
        if (patch.price() != null) {
            vehicle.setPrice(patch.price());
        }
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