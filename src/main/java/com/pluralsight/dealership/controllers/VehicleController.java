package com.pluralsight.dealership.controllers;

import com.pluralsight.dealership.models.Vehicle;
import com.pluralsight.dealership.services.VehicleService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("api/vehicles")
public class VehicleController {


    // Access to service
    private VehicleService vehicleService;

    public VehicleController(VehicleService vehicleService) {
        this.vehicleService = vehicleService;
    }
    //Create one or multiple GET methods: that accept a path param or query string
    //parameter for the following fields:
    //minPrice maxPrice make model minYear
    //maxYear color minMiles maxMiles type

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
    //
    //    /**
    //     * Get a product by id
    //     * ResponseEntity gives us control over the HTTP status code.
    //     * Found the session? Return 200 OK. Didn't find it? Return 404 Not Found.
    //     * This is where that Optional from the service pays off
    //     * @PathVariable extracts {id} from the URL. A request to /api/products/5 sets id to 5.
    //     * @return product or 404 not found
    //     */
    //    @GetMapping("/{id}")
    //    public ResponseEntity<Product> getProductById(@PathVariable Long id){
    //        return productService.getProductById(id)
    //                .map(ResponseEntity::ok)
    //                .orElse(ResponseEntity.notFound().build());
    //    }
}
