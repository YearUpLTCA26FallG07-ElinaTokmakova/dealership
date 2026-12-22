package com.pluralsight.dealership.controllers;

import com.pluralsight.dealership.models.Vehicle;
import com.pluralsight.dealership.services.VehicleService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("api/vehicles")
public class VehicleController {


    // Access to service
    private final VehicleService vehicleService;

    public VehicleController(VehicleService vehicleService) {
        this.vehicleService = vehicleService;
    }

    /**
     * Get all vehicles
     * Inherits /api/vehicles from the class
     *
     * @return list of vehicles
     */
    @GetMapping
    public ResponseEntity<List<Vehicle>> getAllVehicles() {
        return ResponseEntity.ok(vehicleService.getAllVehicles());
    }

    /**
     * Get a vehicle by vin
     *
     * @return vehicle or 404 not found
     */
    @GetMapping("/{vin}")
    public ResponseEntity<Vehicle> getVehicleByVin(@PathVariable String vin) {
        return vehicleService.getVehicleByVin(vin.trim())
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Gets all vehicles above or equal minimum price
     *
     * @return list
     */
    @GetMapping("/minprice/{minPrice}")
    public List<Vehicle> getVehiclesByMinPrice(@PathVariable BigDecimal minPrice) {
        return vehicleService.getVehiclesByMinPrice(minPrice);
    }

    /**
     * Gets all vehicles less or equal maximum price
     *
     * @return list
     */
    @GetMapping("/maxprice/{maxPrice}")
    public List<Vehicle> getVehiclesByMaxPrice(@PathVariable BigDecimal maxPrice) {
        return vehicleService.getVehiclesByMaxPrice(maxPrice);
    }

    /**
     * Get vehicles by make
     *
     * @return list
     */
    @GetMapping("/make/{make}")
    public List<Vehicle> getVehiclesByMake(@PathVariable String make) {
        return vehicleService.getVehiclesByMake(make.trim());
    }

    /**
     * Get vehicles by make
     *
     * @return list
     */
    @GetMapping("/model/{model}")
    public List<Vehicle> getVehiclesByModel(@PathVariable String model) {
        return vehicleService.getVehiclesByModel(model.trim());
    }

    /**
     * Get vehicles by minimum year
     *
     * @return list or 400 bad request if not int
     */
    @GetMapping("/minyear/{minYear}")
    public List<Vehicle> getVehiclesByMinYear(@PathVariable int minYear) {
        return vehicleService.getVehiclesByMinYear(minYear);
    }

    /**
     * Get vehicles by maximum year
     * @return list or 400 bad request if not int
     */
    @GetMapping("/maxyear/{maxYear}")
    public List<Vehicle> getVehiclesByMaxYear(@PathVariable int maxYear) {
        return vehicleService.getVehiclesByMaxYear(maxYear);
    }

    /**
     * Get vehicles by color
     * @return list
     */
    @GetMapping("/color/{color}")
    public List<Vehicle> getVehiclesByColor(@PathVariable String color) {
        return vehicleService.getVehiclesByColor(color.trim());
    }

    /**
     * Get vehicles by type
     * @return list
     */
    @GetMapping("/type/{type}")
    public List<Vehicle> getVehiclesByType(@PathVariable String type) {
        return vehicleService.getVehiclesByType(type.trim());
    }

    /**
     * Get vehicles by minimum miles
     * @return list or 400 bad request if not int
     */
    @GetMapping("/minmiles/{minMiles}")
    public List<Vehicle> getVehiclesByMinMiles(@PathVariable int minMiles) {
        return vehicleService.getVehiclesByMinMiles(minMiles);
    }

    /**
     * Get vehicles by maximum miles
     * @return list or 400 bad request if not int
     */
    @GetMapping("/maxmiles/{maxMiles}")
    public List<Vehicle> getVehiclesByMaxMiles(@PathVariable int maxMiles) {
        return vehicleService.getVehiclesByMaxMiles(maxMiles);
    }

    /**
     * Add a new product
     * @return 201 Created status or 400 bad request if vin already exists in database
     */
    @PostMapping
    public ResponseEntity<?> addNewVehicle(@RequestBody Vehicle vehicle) {
        try {
            Vehicle newVehicle = vehicleService.addNewVehicle(vehicle);
            return ResponseEntity.status(HttpStatus.CREATED).body(newVehicle);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    /**
     * Update existing vehicle
     * @param vin vehicle vin
     * @param vehicle existing vehicle
     * @return 200 OK updated vehicle or 404 not found
     */
    @PutMapping("/{vin}")
    public ResponseEntity<Vehicle> updateVehicle(
            @PathVariable String vin,
            @RequestBody Vehicle vehicle) {

        return vehicleService.updateVehicle(vin, vehicle)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Delete vehicle
     * @return 204 no content
     */
    @DeleteMapping("/{vin}")
    public ResponseEntity<Void> deleteVehicle(@PathVariable String vin){
        vehicleService.deleteVehicle(vin);
        return ResponseEntity.noContent().build();
    }
}
