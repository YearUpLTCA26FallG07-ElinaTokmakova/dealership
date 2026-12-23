package com.pluralsight.dealership.controllers;

import com.pluralsight.dealership.models.LeaseContract;
import com.pluralsight.dealership.services.LeaseContractService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/lease-contracts")
public class LeaseContractController {

    // Access to service
    private final LeaseContractService leaseContractService;

    public LeaseContractController(LeaseContractService leaseContractService) {
        this.leaseContractService = leaseContractService;
    }

    /**
     * Get all lease contracts
     *
     * @return list
     */
    @GetMapping
    public ResponseEntity<List<LeaseContract>> getAllLeaseContracts() {
        return ResponseEntity.ok(leaseContractService.getAllLeaseContracts());
    }

    /**
     * Get a lease contract by id
     *
     * @return contract 200 ok or 404 not found
     */
    @GetMapping("/{id}")
    public ResponseEntity<LeaseContract> getLeaseContractById(@PathVariable Long id) {
        return leaseContractService.getLeaseContractById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Add a new lease contract
     * @return 201 Created status or 400 bad request if required fields are missing or vehicle VIN is not found
     */
    @PostMapping
    public ResponseEntity<?> addNewLeaseContract(@RequestBody LeaseContract contract) {
        try {
            LeaseContract newContract = leaseContractService.addNewLeaseContract(contract);
            return ResponseEntity.status(HttpStatus.CREATED).body(newContract);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
