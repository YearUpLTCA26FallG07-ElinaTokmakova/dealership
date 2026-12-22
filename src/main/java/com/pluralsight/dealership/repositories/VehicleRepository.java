package com.pluralsight.dealership.repositories;

import com.pluralsight.dealership.models.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface VehicleRepository extends JpaRepository<Vehicle, String> {

    // Custom query methods
    // Find by vin
    Optional<Vehicle> findByVinEqualsIgnoreCase(String vin);

    // Find by price
    List<Vehicle> findByPriceGreaterThanEqual(BigDecimal minPrice);
    List<Vehicle> findByPriceLessThanEqual(BigDecimal maxPrice);

    // Find by make
    List<Vehicle> findByMakeContainingIgnoreCase(String make);

    // Find by model
    List<Vehicle> findByModelContainingIgnoreCase(String model);

    // Find by year
    List<Vehicle> findByYearGreaterThanEqual(int minYear);
    List<Vehicle> findByYearLessThanEqual(int maxYear);

    // Find by color
    List<Vehicle> findByColorContainingIgnoreCase(String color);

    // Find by type
    List<Vehicle> findByTypeContainingIgnoreCase(String type);

    // Find by miles
    List<Vehicle> findByMilesGreaterThanEqual(int minMiles);
    List<Vehicle> findByMilesLessThanEqual(int maxMiles);
}
