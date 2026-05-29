package com.aivehicleadvisor.service;

import com.aivehicleadvisor.model.Vehicle;
import com.aivehicleadvisor.repository.VehicleRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class VehicleService {

    private static final Logger log = LoggerFactory.getLogger(VehicleService.class);
    private final VehicleRepository vehicleRepository;

    public VehicleService(VehicleRepository vehicleRepository) {
        this.vehicleRepository = vehicleRepository;
    }

    public List<Vehicle> getAllVehicles() {
        return vehicleRepository.findAll();
    }

    public Optional<Vehicle> getVehicleById(Long id) {
        return vehicleRepository.findById(id);
    }

    /**
     * Filter vehicles in Java — avoids Hibernate 6 JPQL IS NULL param issues.
     * Sorted by: popular DESC, safetyRating DESC, price ASC.
     */
    public List<Vehicle> recommendVehicles(
            String vehicleType, String fuelType,
            Integer minSeats, Double maxPrice, Double minPrice,
            String market, String transmission) {

        return vehicleRepository.findAll().stream()
                .filter(v -> blank(vehicleType)   || v.getVehicleType()  != null && v.getVehicleType().equalsIgnoreCase(vehicleType))
                .filter(v -> blank(fuelType)      || v.getFuelType()     != null && v.getFuelType().equalsIgnoreCase(fuelType))
                .filter(v -> blank(market)        || v.getMarket()       != null && v.getMarket().equalsIgnoreCase(market))
                .filter(v -> blank(transmission)  || v.getTransmission() != null && v.getTransmission().toLowerCase().contains(transmission.toLowerCase()))
                .filter(v -> minSeats  == null    || (v.getSeatingCapacity() != null && v.getSeatingCapacity() >= minSeats))
                .filter(v -> minPrice  == null    || (v.getPrice()           != null && v.getPrice() >= minPrice))
                .filter(v -> maxPrice  == null    || (v.getPrice()           != null && v.getPrice() <= maxPrice))
                .sorted(Comparator
                        .comparing((Vehicle v) -> v.getPopular() != null && v.getPopular() ? 0 : 1)
                        .thenComparing(Comparator.comparingInt((Vehicle v) -> v.getSafetyRating() != null ? v.getSafetyRating() : 0).reversed())
                        .thenComparingDouble(v -> v.getPrice() != null ? v.getPrice() : Double.MAX_VALUE))
                .collect(Collectors.toList());
    }

    public Vehicle saveVehicle(Vehicle vehicle) {
        return vehicleRepository.save(vehicle);
    }

    public boolean vehicleExists(String make, String model, Integer year) {
        return vehicleRepository.existsByMakeAndModelAndYear(make, model, year);
    }

    public long countVehicles() {
        return vehicleRepository.count();
    }

    private boolean blank(String s) {
        return s == null || s.isBlank();
    }
}
