package com.pluralsight.dealership.controllers;

import com.pluralsight.dealership.models.Vehicle;
import com.pluralsight.dealership.services.VehicleService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("api/vehicles")
public class VehicleController {


    // Access to service
    private VehicleService vehicleService;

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
     * @return vehicle or 404 not found
     * @PathVariable extracts {vin} from the URL.
     */
    @GetMapping("/{vin}")
    public ResponseEntity<Vehicle> getVehicleByVin(@PathVariable String vin) {
        return vehicleService.getVehicleByVin(vin.trim())
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Gets all vehicles above or equal minimum price
     * @return list
     */
    @GetMapping("/minprice/{minPrice}")
    public List<Vehicle> getVehiclesByMinPrice(@PathVariable BigDecimal minPrice) {
        return vehicleService.getVehiclesByMinPrice(minPrice);
    }

    /**
     * Gets all vehicles less or equal maximum price
     * @return list
     */
    @GetMapping("/maxprice/{maxPrice}")
    public List<Vehicle> getVehiclesByMaxPrice(@PathVariable BigDecimal maxPrice) {
        return vehicleService.getVehiclesByMaxPrice(maxPrice);
    }

    /**
     * Get vehicles by make
     * @return list
     */
    @GetMapping("/make/{make}")
    public List<Vehicle> getVehiclesByMake(@PathVariable String make) {
        return vehicleService.getVehiclesByMake(make.trim());
    }

    /**
     * Get vehicles by make
     * @return list
     */
    @GetMapping("/model/{model}")
    public List<Vehicle> getVehiclesByModel(@PathVariable String model) {
        return vehicleService.getVehiclesByModel(model.trim());
    }
    //todo minYear
    //todo maxYear
    //todo color
    //todo minMiles
    //todo maxMiles
    //todo type
}
