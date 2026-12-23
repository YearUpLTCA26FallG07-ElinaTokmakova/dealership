package com.pluralsight.dealership.models;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@MappedSuperclass
public abstract class Contract {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "contract_id")
    private Long contractId;

    @Column(name = "contract_date")
    private String date;

    @Column(name = "customer_name")
    private String name;

    @Column(name = "customer_email")
    private String customerEmail;

    @ManyToOne(optional = false) // Every contract must have a Vehicle
    // name: column name in contracts table
    // referencedColumnName: column name in vehicles table
    // nullable = false: column cannot be empty
    @JoinColumn(name = "vin", referencedColumnName = "vin", nullable = false)
    private Vehicle vehicleSold;

    @Column(name = "total_price")
    private BigDecimal totalPrice;

    @Column(name = "monthly_payment")
    private BigDecimal monthlyPayment;

    public Contract() {}

    public Contract(Long contractId, String date, String name, String customerEmail, Vehicle vehicleSold) {
        this.contractId = contractId;
        this.date = (date == null || date.isBlank()) ? LocalDate.now().toString() : date;
        this.name = name;
        this.customerEmail = customerEmail;
        this.vehicleSold = vehicleSold;
    }

    public Long getContractId() {
        return contractId;
    }

    public void setContractId(Long contractId) {
        this.contractId = contractId;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCustomerEmail() {
        return customerEmail;
    }

    public void setCustomerEmail(String customerEmail) {
        this.customerEmail = customerEmail;
    }

    public Vehicle getVehicleSold() {
        //VIN|YEAR|MAKE|MODEL|VEHICLE_TYPE|COLOR|ODOMETER|VEHICLE_PRICE;
        return vehicleSold;
    }

    public void setVehicleSold(Vehicle vehicleSold) {
        this.vehicleSold = vehicleSold;
    }

    // Child classes must override this method
    public abstract BigDecimal getTotalPrice();

    public void setTotalPrice(BigDecimal totalPrice) {
        this.totalPrice = totalPrice;
    }

    // Child classes must override this method
    public abstract BigDecimal getMonthlyPayment();

    public void setMonthlyPayment(BigDecimal monthlyPayment) {
        this.monthlyPayment = monthlyPayment;
    }

}
