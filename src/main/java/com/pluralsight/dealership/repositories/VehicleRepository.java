package com.pluralsight.dealership.repositories;

import com.pluralsight.dealership.models.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface VehicleRepository extends JpaRepository<Vehicle, String> {

    // Custom query methods
    Optional<Vehicle> findByVinEqualsIgnoreCase(String vin);

    List<Vehicle> findByPriceGreaterThanEqual(BigDecimal minPrice);
    List<Vehicle> findByPriceLessThanEqual(BigDecimal maxPrice);

    List<Vehicle> findByMakeContainingIgnoreCase(String make);

    List<Vehicle> findByModelContainingIgnoreCase(String model);

    List<Vehicle> findByYearGreaterThanEqual(int minYear);
    List<Vehicle> findByYearLessThanEqual(int maxYear);
}
