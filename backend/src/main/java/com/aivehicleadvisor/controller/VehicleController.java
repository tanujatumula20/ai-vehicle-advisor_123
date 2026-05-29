package com.aivehicleadvisor.controller;

import com.aivehicleadvisor.model.Vehicle;
import com.aivehicleadvisor.service.VehicleService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/vehicles")
public class VehicleController {

    private static final Logger log = LoggerFactory.getLogger(VehicleController.class);
    private final VehicleService vehicleService;

    public VehicleController(VehicleService vehicleService) {
        this.vehicleService = vehicleService;
    }

    /** GET /api/vehicles */
    @GetMapping
    public ResponseEntity<List<Vehicle>> getAllVehicles() {
        return ResponseEntity.ok(vehicleService.getAllVehicles());
    }

    /** GET /api/vehicles/{id} */
    @GetMapping("/{id}")
    public ResponseEntity<Vehicle> getVehicleById(@PathVariable Long id) {
        return vehicleService.getVehicleById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * GET /api/vehicles/recommend
     * Params: vehicleType, fuelType, minSeats, minPrice, maxPrice, market, transmission
     */
    @GetMapping("/recommend")
    public ResponseEntity<List<Vehicle>> recommend(
            @RequestParam(required = false) String  vehicleType,
            @RequestParam(required = false) String  fuelType,
            @RequestParam(required = false) Integer minSeats,
            @RequestParam(required = false) Double  minPrice,
            @RequestParam(required = false) Double  maxPrice,
            @RequestParam(required = false) String  market,
            @RequestParam(required = false) String  transmission
    ) {
        List<Vehicle> results = vehicleService.recommendVehicles(
                vehicleType, fuelType, minSeats, maxPrice, minPrice, market, transmission);
        return ResponseEntity.ok(results);
    }

    /** GET /api/vehicles/count */
    @GetMapping("/count")
    public ResponseEntity<Map<String, Long>> count() {
        return ResponseEntity.ok(Map.of("total", vehicleService.countVehicles()));
    }

    /**
     * GET /api/vehicles/emi
     * Calculate EMI for a vehicle loan.
     *
     * Params:
     *   vehiclePrice    – total on-road price in INR
     *   downPayment     – down payment amount in INR
     *   interestRate    – annual interest rate (%)
     *   tenureMonths    – loan tenure in months
     *
     * Returns: emi, totalAmount, totalInterest, loanAmount, tenureMonths
     *
     * Formula: EMI = P × r × (1+r)^n / ((1+r)^n - 1)
     *   where P = principal, r = monthly rate, n = tenure months
     */
    @GetMapping("/emi")
    public ResponseEntity<Map<String, Object>> calculateEmi(
            @RequestParam double vehiclePrice,
            @RequestParam double downPayment,
            @RequestParam double interestRate,
            @RequestParam int    tenureMonths
    ) {
        double principal    = vehiclePrice - downPayment;
        double monthlyRate  = interestRate / 12.0 / 100.0;
        double emi;

        if (monthlyRate == 0) {
            emi = principal / tenureMonths;
        } else {
            double factor = Math.pow(1 + monthlyRate, tenureMonths);
            emi = principal * monthlyRate * factor / (factor - 1);
        }

        double totalAmount   = emi * tenureMonths;
        double totalInterest = totalAmount - principal;

        return ResponseEntity.ok(Map.of(
                "emi",           Math.round(emi),
                "loanAmount",    Math.round(principal),
                "totalAmount",   Math.round(totalAmount),
                "totalInterest", Math.round(totalInterest),
                "tenureMonths",  tenureMonths,
                "interestRate",  interestRate,
                "downPayment",   Math.round(downPayment)
        ));
    }
}
