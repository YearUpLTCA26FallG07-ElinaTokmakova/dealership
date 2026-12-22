package com.pluralsight.dealership.repositories;

import com.pluralsight.dealership.models.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface VehicleRepository extends JpaRepository<Vehicle, String> {

    // Custom query methods
    Optional<Vehicle> findByVinEqualsIgnoreCase(String vin);
//    List<Vehicle> findByCategoryIgnoreCase(String category);
}
