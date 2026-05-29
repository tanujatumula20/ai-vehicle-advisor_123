package com.aivehicleadvisor.service;

import com.aivehicleadvisor.model.Vehicle;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class DataSeeder implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(DataSeeder.class);
    private final VehicleService vehicleService;

    public DataSeeder(VehicleService vehicleService) {
        this.vehicleService = vehicleService;
    }

    @Override
    public void run(String... args) {
        if (vehicleService.countVehicles() > 0) {
            log.info("Database already seeded — skipping.");
            return;
        }
        log.info("Seeding vehicle data...");
        List<Vehicle> all = new ArrayList<>();
        // Original brands
        all.addAll(VehicleData.marutiVehicles());
        all.addAll(VehicleData.tataVehicles());
        all.addAll(VehicleData.mahindraVehicles());
        all.addAll(VehicleData.hyundaiVehicles());
        all.addAll(VehicleData.hondaVehicles());
        all.addAll(VehicleData.toyotaVehicles());
        all.addAll(VehicleData.kiaVehicles());
        all.addAll(VehicleData.mgVehicles());
        // New fuel types & vehicle types
        all.addAll(VehicleData.cngVehicles());
        all.addAll(VehicleData.hybridVehicles());
        all.addAll(VehicleData.premiumEvVehicles());
        all.addAll(VehicleData.sedanVehicles());
        all.addAll(VehicleData.coupeVehicles());
        all.addAll(VehicleData.vanVehicles());
        all.addAll(VehicleData.truckVehicles());
        all.forEach(vehicleService::saveVehicle);
        log.info("Seeded {} vehicles successfully.", all.size());
    }
}
