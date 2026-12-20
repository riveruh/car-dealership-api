package com.pluralsight.dealership.services;

import com.pluralsight.dealership.dto.VehicleMapper;
import com.pluralsight.dealership.dto.VehiclePatchRequest;
import com.pluralsight.dealership.dto.VehicleRequest;
import com.pluralsight.dealership.dto.VehicleResponse;
import com.pluralsight.dealership.dto.VehicleSearchParams;
import com.pluralsight.dealership.models.Vehicle;
import com.pluralsight.dealership.models.VehicleType;
import com.pluralsight.dealership.repositories.VehicleRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class VehicleService {

    private final VehicleRepository vehicleRepository;

    public VehicleService(VehicleRepository vehicleRepository) {
        this.vehicleRepository = vehicleRepository;
    }

    public List<VehicleResponse> search(VehicleSearchParams params) {
        VehicleType vehicleType = params.vehicleType();
        if (vehicleType == null) {
            vehicleType = params.type();
        }

        List<Vehicle> vehicles = vehicleRepository.search(
                cleanFilter(params.make()),
                cleanFilter(params.model()),
                params.minPrice(),
                params.maxPrice(),
                vehicleType,
                params.minYear(),
                params.maxYear(),
                cleanFilter(params.color()),
                params.minMiles(),
                params.maxMiles()
        );

        return vehicles.stream()
                .map(VehicleMapper::toResponse)
                .toList();
    }

    public Optional<VehicleResponse> findById(Long id) {
        return vehicleRepository.findById(id)
                .map(VehicleMapper::toResponse);
    }

    public VehicleResponse create(VehicleRequest request) {
        Vehicle vehicle = VehicleMapper.toEntity(request);
        Vehicle saved = vehicleRepository.save(vehicle);
        return VehicleMapper.toResponse(saved);
    }

    @Transactional
    public Optional<VehicleResponse> update(Long id, VehicleRequest request) {
        return vehicleRepository.findById(id).map(vehicle -> {
            VehicleMapper.applyUpdate(vehicle, request);
            return VehicleMapper.toResponse(vehicle);
        });
    }

    @Transactional
    public Optional<VehicleResponse> patch(Long id, VehiclePatchRequest request) {
        return vehicleRepository.findById(id).map(vehicle -> {
            VehicleMapper.applyPatch(vehicle, request);
            return VehicleMapper.toResponse(vehicle);
        });
    }

    @Transactional
    public boolean delete(Long id) {
        Optional<Vehicle> vehicle = vehicleRepository.findById(id);

        if (vehicle.isEmpty()) {
            return false;
        }

        vehicleRepository.delete(vehicle.get());
        return true;
    }

    private String cleanFilter(String value) {
        if (value == null || value.isBlank()) {
            return null;
        }
        return value.trim();
    }
}