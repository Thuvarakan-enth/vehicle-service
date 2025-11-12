package com.example.vehicle_service.controller;

import com.example.vehicle_service.entity.Vehicle;
import com.example.vehicle_service.repository.VehicleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/vehicles")
public class VehicleController {

    @Autowired
    private VehicleRepository vehicleRepository;

    @GetMapping("/year/{year}")
    public ResponseEntity<List<Vehicle>> getVehiclesByYear(@PathVariable int year) {
        List<Vehicle> vehicles = vehicleRepository.findByServiceYear(year);
        if (vehicles.isEmpty()) return ResponseEntity.noContent().build();
        return ResponseEntity.ok(vehicles);
    }

    @GetMapping("/{serviceId}/type")
    public ResponseEntity<String> getVehicleType(@PathVariable Long serviceId) {
        String type = vehicleRepository.findVehicleTypeByServiceId(serviceId);
        if (type == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(type);
    }

    @DeleteMapping("/year/{year}")
    public ResponseEntity<String> deleteVehiclesByYear(@PathVariable int year) {
        vehicleRepository.deleteByServiceYear(year);
        return ResponseEntity.ok("Deleted all vehicle records for year " + year);
    }
}
