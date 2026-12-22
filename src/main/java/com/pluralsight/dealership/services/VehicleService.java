package com.pluralsight.dealership.services;

import com.pluralsight.dealership.models.Vehicle;
import com.pluralsight.dealership.repositories.VehicleRepository;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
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
     * @return list of vehicles
     */
    public List<Vehicle> getAllVehicles() {
        return vehicleRepository.findAll();
    }

    /**
     * Gets vehicle by vin
     * @return one vehicle or exception message
     */
    public Optional<Vehicle> getVehicleByVin(String vin) {
        return vehicleRepository.findByVinEqualsIgnoreCase(vin.trim());
    }

    /**
     * Gets vehicles above or equal minimum price
     * @param minPrice minimum price for vehicle
     * @return list
     */
    public List<Vehicle> getVehiclesByMinPrice(BigDecimal minPrice) {
        return vehicleRepository.findByPriceGreaterThanEqual(minPrice);
    }

    /**
     * Gets vehicles less or equal maximum price
     * @param maxPrice maximum price for vehicle
     * @return list
     */
    public List<Vehicle> getVehiclesByMaxPrice(BigDecimal maxPrice) {
        return vehicleRepository.findByPriceLessThanEqual(maxPrice);
    }

    /**
     * Gets vehicles by make
     * @param make prompt, case-insensitive and trims leading and trailing spaces
     * @return list where vehicles' make matches partially or fully
     */
    public List<Vehicle> getVehiclesByMake(String make) {
        return vehicleRepository.findByMakeContainingIgnoreCase(make.trim());
    }

    /**
     * Gets vehicles by model
     * @param model prompt, case-insensitive and trims leading and trailing spaces
     * @return list where vehicles' model matches partially or fully
     */
    public List<Vehicle> getVehiclesByModel(String model) {
        return vehicleRepository.findByModelContainingIgnoreCase(model.trim());
    }

    /**
     * Gets vehicles by minimum year
     * @param minYear oldest year of vehicle
     * @return vehicles equal or newer than prompted year
     */
    public List<Vehicle> getVehiclesByMinYear(int minYear) {
        return vehicleRepository.findByYearGreaterThanEqual(minYear);
    }

    /**
     * Gets vehicles by maximum year
     * @param maxYear newest year of vehicle
     * @return vehicles equal or older than prompted year
     */
    public List<Vehicle> getVehiclesByMaxYear(int maxYear) {
        return vehicleRepository.findByYearLessThanEqual(maxYear);
    }

    /**
     * Gets vehicles by color
     * @param color prompt, case-insensitive and trims leading and trailing spaces
     * @return list
     */
    public List<Vehicle> getVehiclesByColor(String color) {
        return vehicleRepository.findByColorContainingIgnoreCase(color);
    }

    /**
     * Gets vehicles by type
     * @param type prompt, case-insensitive and trims leading and trailing spaces
     * @return list
     */
    public List<Vehicle> getVehiclesByType(String type) {
        return vehicleRepository.findByTypeContainingIgnoreCase(type);
    }

    /**
     * Gets vehicles by minimum miles
     * @param minMiles minimum miles prompted
     * @return vehicles with equal or more miles
     */
    public List<Vehicle> getVehiclesByMinMiles(int minMiles) {
        return vehicleRepository.findByMilesGreaterThanEqual(minMiles);
    }

    /**
     * Gets vehicles by maximum miles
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

        if (vehicleRepository.existsById(vin)) {
            throw new IllegalArgumentException("Vehicle already exists with this VIN: " + vin);
        }

        return vehicleRepository.save(vehicle);
    }
    //        // Check if category is blank
//        if (product.getCategory().isBlank()
//                || product.getCategory() == null) {
//            throw new IllegalArgumentException("Product category cannot be blank.");
//        }
//
//        // Check if price is less than zero
//        if (product.getPrice().compareTo(new BigDecimal("0.00")) < 0) {
//            throw new IllegalArgumentException("Product unit price should be more than 0.");
//        }
}
//
//    /**
//     * Finds existing product by id and updates other fields
//     *
//     * @param id             product id
//     * @param updatedProduct product with new fields
//     * @return updated optional product or null if not found
//     */
//    public Optional<Product> updateProduct(Long id, Product updatedProduct) {
//        return productRepository.findById(id)
//
//                // Calls lambda only if a Product was found
//                // If the Optional is empty, the lambda is skipped and Optional.empty() is returned automatically
//                .map(existing -> {
//                    if (updatedProduct.getName() != null) {
//                        existing.setName(updatedProduct.getName());
//                    }
//                    if (updatedProduct.getCategory() != null) {
//                        existing.setCategory(updatedProduct.getCategory());
//                    }
//                    if (updatedProduct.getPrice() != null) {
//                        existing.setPrice(updatedProduct.getPrice());
//                    }
//                    return productRepository.save(existing);
//                });
//    }
//
//    /**
//     * Find existing product by id and deletes it
//     *
//     * @param id product id
//     */
//    public void deleteProduct(Long id) {
//        productRepository.deleteById(id);
//    }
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
