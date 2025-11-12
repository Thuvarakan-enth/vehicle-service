package com.example.vehicle_service.entity;

import jakarta.persistence.*;

@Entity
public class Vehicle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long serviceId;
    private String vehicleType;
    private int serviceYear;

    // Constructors
    public Vehicle() {}
    public Vehicle(String vehicleType, int serviceYear) {
        this.vehicleType = vehicleType;
        this.serviceYear = serviceYear;
    }

    // Getters & Setters
    public Long getServiceId() { return serviceId; }
    public void setServiceId(Long serviceId) { this.serviceId = serviceId; }
    public String getVehicleType() { return vehicleType; }
    public void setVehicleType(String vehicleType) { this.vehicleType = vehicleType; }
    public int getServiceYear() { return serviceYear; }
    public void setServiceYear(int serviceYear) { this.serviceYear = serviceYear; }
}
