package com.pluralsight.dealership.services;

import com.pluralsight.dealership.models.Vehicle;
import com.pluralsight.dealership.repositories.VehicleRepository;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class VehicleService {

    private final VehicleRepository vehicleRepository;

    public VehicleService(VehicleRepository vehicleRepository) {
        this.vehicleRepository = vehicleRepository;
    }

    /**
     * Gets all vehicles from database
     *
     * @return list of vehicles
     */
    public List<Vehicle> getAllVehicles() {
        return vehicleRepository.findAll();
    }

    /**
     * Gets vehicle by vin
     *
     * @return one vehicle or exception message
     */
    public Optional<Vehicle> getVehicleByVin(String vin) {
        return vehicleRepository.findByVinEqualsIgnoreCase(vin.trim());
    }

    /**
     * Gets vehicles above or equal minimum price
     *
     * @param minPrice minimum price for vehicle
     * @return list
     */
    public List<Vehicle> getVehiclesByMinPrice(BigDecimal minPrice) {
        return vehicleRepository.findByPriceGreaterThanEqual(minPrice);
    }

    /**
     * Gets vehicles less or equal maximum price
     *
     * @param maxPrice maximum price for vehicle
     * @return list
     */
    public List<Vehicle> getVehiclesByMaxPrice(BigDecimal maxPrice) {
        return vehicleRepository.findByPriceLessThanEqual(maxPrice);
    }

    /**
     * Gets vehicles by make
     *
     * @param make prompt, case-insensitive and trims leading and trailing spaces
     * @return list where vehicles' make matches partially or fully
     */
    public List<Vehicle> getVehiclesByMake(String make) {
        return vehicleRepository.findByMakeContainingIgnoreCase(make.trim());
    }

    /**
     * Gets vehicles by model
     *
     * @param model prompt, case-insensitive and trims leading and trailing spaces
     * @return list where vehicles' model matches partially or fully
     */
    public List<Vehicle> getVehiclesByModel(String model) {
        return vehicleRepository.findByModelContainingIgnoreCase(model.trim());
    }

    /**
     * Gets vehicles by minimum year
     *
     * @param minYear oldest year of vehicle
     * @return vehicles equal or newer than prompted year
     */
    public List<Vehicle> getVehiclesByMinYear(int minYear) {
        return vehicleRepository.findByYearGreaterThanEqual(minYear);
    }

    /**
     * Gets vehicles by maximum year
     *
     * @param maxYear newest year of vehicle
     * @return vehicles equal or older than prompted year
     */
    public List<Vehicle> getVehiclesByMaxYear(int maxYear) {
        return vehicleRepository.findByYearLessThanEqual(maxYear);
    }

    /**
     * Gets vehicles by color
     *
     * @param color prompt, case-insensitive and trims leading and trailing spaces
     * @return list
     */
    public List<Vehicle> getVehiclesByColor(String color) {
        return vehicleRepository.findByColorContainingIgnoreCase(color);
    }

    /**
     * Gets vehicles by type
     *
     * @param type prompt, case-insensitive and trims leading and trailing spaces
     * @return list
     */
    public List<Vehicle> getVehiclesByType(String type) {
        return vehicleRepository.findByTypeContainingIgnoreCase(type);
    }

    /**
     * Gets vehicles by minimum miles
     *
     * @param minMiles minimum miles prompted
     * @return vehicles with equal or more miles
     */
    public List<Vehicle> getVehiclesByMinMiles(int minMiles) {
        return vehicleRepository.findByMilesGreaterThanEqual(minMiles);
    }

    /**
     * Gets vehicles by maximum miles
     *
     * @param maxMiles maximum miles prompted
     * @return vehicles with equal or fewer miles
     */
    public List<Vehicle> getVehiclesByMaxMiles(int maxMiles) {
        return vehicleRepository.findByMilesLessThanEqual(maxMiles);
    }


    /**
     * Add new vehicle
     * All fields should be not empty.
     * Vin should be 17 characters long.
     * Price should be more than 0.
     *
     * @return added product or 400 bad request with error message.
     */
    public Vehicle addNewVehicle(Vehicle vehicle) {
        String vin = vehicle.getVin().trim().toUpperCase();
        vehicle.setVin(vin);

        // Check if VIN exists in database
        if (vehicleRepository.existsById(vin)) {
            throw new IllegalArgumentException("Vehicle already exists with this VIN: " + vin);
        }

        // Validate fields
        if(vin.isBlank()) {
            throw new IllegalArgumentException("VIN is required.");
        }
        if(vin.length() != 17) {
            throw new IllegalArgumentException("VIN should be 17 characters long.");
        }
        if (vehicle.getYear() == null) {
            throw new IllegalArgumentException("Year is required.");
        }
        if (vehicle.getYear() < 1900
                || vehicle.getYear() > LocalDate.now().getYear()) {
            throw new IllegalArgumentException("Year should be between 1900 and current year.");
        }
        if (vehicle.getMake() == null
                || vehicle.getMake().isBlank()) {
            throw new IllegalArgumentException("Make is required.");
        }
        if (vehicle.getModel() == null
                || vehicle.getModel().isBlank()) {
            throw new IllegalArgumentException("Model is required.");
        }
        if (vehicle.getColor() == null
                || vehicle.getColor().isBlank()) {
            throw new IllegalArgumentException("Color is required.");
        }
        if (vehicle.getType() == null
                || vehicle.getType().isBlank()) {
            throw new IllegalArgumentException("Type is required.");
        }
        if (vehicle.getPrice() == null) {
            throw new IllegalArgumentException("Price is required.");
        }
        if (vehicle.getPrice().compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Price should be more than 0.00.");
        }
        if (vehicle.getMiles() == null) {
            throw new IllegalArgumentException("Miles are required.");
        }
        if (vehicle.getMiles() < 0) {
            throw new IllegalArgumentException("Miles should be greater or equal to 0.");
        }
        return vehicleRepository.save(vehicle);
    }

    /**
     * Finds existing vehicle by vin and updates other fields
     *
     * @param vin     vehicle vin
     * @param updated new fields for vehicle
     * @return updated optional product or null if not found
     */
    public Optional<Vehicle> updateVehicle(String vin, Vehicle updated) {
        return vehicleRepository.findByVinEqualsIgnoreCase(vin.trim().toUpperCase())

                // Calls lambda only if vehicle was found
                // If the Optional is empty, the lambda is skipped and Optional.empty() is returned automatically
                .map(existing -> {
                    if (updated.getMake() != null
                            && !updated.getMake().isBlank()) {
                        existing.setMake(updated.getMake());
                    }
                    if (updated.getModel() != null
                            && !updated.getModel().isBlank()) {
                        existing.setModel(updated.getModel());
                    }
                    if (updated.getColor() != null
                            && !updated.getColor().isBlank()) {
                        existing.setColor(updated.getColor());
                    }
                    if (updated.getType() != null
                            && !updated.getType().isBlank()) {
                        existing.setType(updated.getType());
                    }
                    if (updated.getYear() != null
                            && updated.getYear() > 1900) {
                        existing.setYear(updated.getYear());
                    }
                    if (updated.getMiles() != null
                            && updated.getMiles() >= 0) {
                        existing.setMiles(updated.getMiles());
                    }
                    if (updated.getPrice() != null
                            && updated.getPrice().compareTo(new BigDecimal("0")) > 0) {
                        existing.setPrice(updated.getPrice());
                    }
                    return vehicleRepository.save(existing);
                });
    }

    /**
     * Find existing vehicle by vin and delete it
     */
    public void deleteVehicle(String vin) {
        vehicleRepository.deleteById(vin);
    }
}


//
//    /**
//     * Find products by id
//     *
//     * @return list of products
//     */
//    public List<Product> getProductsByName(String name) {
//        return productRepository.findByNameContainingIgnoreCase(name);
//    }
//
//    /**
//     * Find products by id
//     *
//     * @return list of products
//     */
//    public List<Product> getProductsByCategory(String category) {
//        return productRepository.findByCategoryIgnoreCase(category);
//    }
//}
