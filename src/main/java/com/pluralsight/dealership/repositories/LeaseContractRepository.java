package com.pluralsight.dealership.repositories;

import com.pluralsight.dealership.models.LeaseContract;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LeaseContractRepository extends JpaRepository<LeaseContract, Long> {
}