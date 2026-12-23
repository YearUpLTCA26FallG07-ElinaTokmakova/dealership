package com.pluralsight.dealership.services;

import com.pluralsight.dealership.models.LeaseContract;
import com.pluralsight.dealership.models.Vehicle;
import com.pluralsight.dealership.repositories.LeaseContractRepository;
import com.pluralsight.dealership.repositories.VehicleRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;
import java.util.Optional;

@Service
public class LeaseContractService {

    private final LeaseContractRepository leaseContractRepository;
    private final VehicleRepository vehicleRepository;

    public LeaseContractService(LeaseContractRepository leaseContractRepository,
                                VehicleRepository vehicleRepository) {
        this.leaseContractRepository = leaseContractRepository;
        this.vehicleRepository = vehicleRepository;
    }

    /**
     * Get all lease contracts
     *
     * @return list
     */
    @GetMapping
    public List<LeaseContract> getAllLeaseContracts() {
        return leaseContractRepository.findAll();
    }

    /**
     * Get lease contract by id
     *
     * @return one lease contract or empty optional
     */
    @GetMapping
    public Optional<LeaseContract> getLeaseContractById(Long id) {
        return leaseContractRepository.findById(id);
    }

    /**
     * Add lease contract.
     * Validates required fields, resolves the vehicle by VIN,
     * and computes the lease values from the vehicle's price.
     *
     * @return added lease contract, or IllegalArgumentException for invalid input.
     * If vin doesn't exist: 400 bad request
     */
    public LeaseContract addNewLeaseContract(LeaseContract contract) {
        if (contract == null) {
            throw new IllegalArgumentException("Contract is required.");
        }
        if (contract.getName() == null || contract.getName().isBlank()) {
            throw new IllegalArgumentException("Customer name is required.");
        }
        if (contract.getCustomerEmail() == null || contract.getCustomerEmail().isBlank()) {
            throw new IllegalArgumentException("Customer email is required.");
        }
        Vehicle requestedVehicle = contract.getVehicleSold();
        if (requestedVehicle == null
                || requestedVehicle.getVin() == null
                || requestedVehicle.getVin().isBlank()) {
            throw new IllegalArgumentException("Vehicle VIN is required.");
        }

        String vin = requestedVehicle.getVin().trim().toUpperCase();
        Vehicle vehicle = vehicleRepository.findById(vin)
                .orElseThrow(() -> new IllegalArgumentException("Vehicle not found with VIN: " + vin));

        LeaseContract newContract = new LeaseContract(
                null,
                contract.getDate(),
                contract.getName(),
                contract.getCustomerEmail(),
                vehicle);
        return leaseContractRepository.save(newContract);
    }
}
