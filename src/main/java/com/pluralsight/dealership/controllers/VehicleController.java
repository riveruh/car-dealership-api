package com.pluralsight.dealership.controllers;

import com.pluralsight.dealership.dto.VehiclePatchRequest;
import com.pluralsight.dealership.dto.VehicleRequest;
import com.pluralsight.dealership.dto.VehicleResponse;
import com.pluralsight.dealership.dto.VehicleSearchParams;
import com.pluralsight.dealership.services.VehicleService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/vehicles")
@CrossOrigin(origins = "*")
public class VehicleController {

    private final VehicleService vehicleService;

    public VehicleController(VehicleService vehicleService) {
        this.vehicleService = vehicleService;
    }

    @GetMapping
    public List<VehicleResponse> getAllVehicles(
            @ModelAttribute VehicleSearchParams params) {
        return vehicleService.search(params);
    }

    @GetMapping("/{id}")
    public ResponseEntity<VehicleResponse> getVehicleById(
            @PathVariable("id") Long id) {
        return ResponseEntity.of(vehicleService.findById(id));
    }

    @PostMapping
    public ResponseEntity<VehicleResponse> createVehicle(
            @RequestBody VehicleRequest request) {
        VehicleResponse saved = vehicleService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<VehicleResponse> updateVehicle(
            @PathVariable("id") Long id,
            @RequestBody VehicleRequest request) {
        return ResponseEntity.of(vehicleService.update(id, request));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<VehicleResponse> patchVehicle(
            @PathVariable("id") Long id,
            @RequestBody VehiclePatchRequest request) {
        return ResponseEntity.of(vehicleService.patch(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteVehicle(@PathVariable("id") Long id) {
        if (vehicleService.delete(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}