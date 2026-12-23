package com.pluralsight.dealership.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Entity
@Table(name="lease_contracts")
public class LeaseContract extends Contract {

    @Column(name = "expected_ending_value")
    private BigDecimal expectedEndingValue; // 50% of the original price

    @Column(name = "lease_fee")
    private BigDecimal leaseFee; // 7% of the original price

    @Column(name = "lease_percent")
    private BigDecimal leasePercent; // 4.0% annual rate as a decimal fraction (0.04)

    @JsonCreator
    public LeaseContract() {}

    public LeaseContract(Long contractId, String date, String name, String customerEmail, Vehicle vehicleSold) {
        super(contractId, date, name, customerEmail, vehicleSold);
        if (vehicleSold == null || vehicleSold.getPrice() == null) {
            throw new IllegalArgumentException("Vehicle with a valid price is required.");
        }
        BigDecimal price = vehicleSold.getPrice();
        this.expectedEndingValue = price // 50% of the original price
                .divide(BigDecimal.valueOf(2.00))
                .setScale(2, RoundingMode.HALF_UP);
        this.leaseFee = price // 7% of the original price
                .multiply(BigDecimal.valueOf(0.07))
                .setScale(2, RoundingMode.HALF_UP);
        this.leasePercent = BigDecimal.valueOf(0.04); // All leases are financed at 4.0% for 36 months
        setTotalPrice(getTotalPrice());
        setMonthlyPayment(getMonthlyPayment());
    }

    public BigDecimal getExpectedEndingValue() {
        return expectedEndingValue;
    }

    public void setExpectedEndingValue(BigDecimal expectedEndingValue) {
        this.expectedEndingValue = expectedEndingValue;
    }

    public BigDecimal getLeaseFee() {
        return leaseFee;
    }

    public void setLeaseFee(BigDecimal leaseFee) {
        this.leaseFee = leaseFee;
    }

    public BigDecimal getLeasePercent() {
        return leasePercent;
    }

    public void setLeasePercent(BigDecimal leasePercent) {
        this.leasePercent = leasePercent;
    }

    @Override
    public BigDecimal getTotalPrice() {
        // Total price of a lease = Expected Ending Value + Lease Fee
        return getExpectedEndingValue()
                .add(getLeaseFee())
                .setScale(2, RoundingMode.HALF_UP);
    }

    @Override
    public BigDecimal getMonthlyPayment() {
        // Monthly payment = (lease percent * total price * years + total price) / 36
        return leasePercent
                .multiply(getTotalPrice())
                .multiply(BigDecimal.valueOf(3)) // All leases are financed at 4.0% for 36 months = 3 years
                .add(getTotalPrice())
                .divide(BigDecimal.valueOf(36), 2, RoundingMode.HALF_UP);
    }


    @Override // Display contract info to customer
    public String toString() {
        return "\nLease contract" +
                "\nVehicle: " + getVehicleSold().getYear()
                + "|" + getVehicleSold().getMake() + "|" + getVehicleSold().getModel()
                + "|" + getVehicleSold().getType() + "|" + getVehicleSold().getColor()
                + "|" + getVehicleSold().getMiles() + " miles " +
                "\nBase price: $" + getVehicleSold().getPrice() +
                "\nResidual price after paying off: $" + getExpectedEndingValue() +
                "\nLease fee: $" + getLeaseFee() +
                "\nLease percent: " + getLeasePercent().multiply(BigDecimal.valueOf(100)) + "%" +
                "\n-----------------------------------------------------------------" +
                "\nTotal price: $" + getTotalPrice() +
                "\nYou will pay: $" + getMonthlyPayment() + "/month for 36 months";
    }

    // This method formats contract values for pipe-delimited file format
    public String toEncodedString() {
        // CONTRACT_TYPE|DATE|CUSTOMER_NAME|CUSTOMER_EMAIL|VIN|YEAR|MAKE|MODEL|
        //  VEHICLE_TYPE|COLOR|ODOMETER|VEHICLE_PRICE|
        //  EXPECTED_ENDING_VALUE|LEASE_FEE|TOTAL_PRICE|MONTHLY_PAYMENT
        return "\n" + "LEASE" + "|" + getDate() + "|" + getName() + "|" + getCustomerEmail()
                + "|" + getVehicleSold().getVin() + "|" + getVehicleSold().getYear()
                + "|" + getVehicleSold().getMake() + "|" + getVehicleSold().getModel()
                + "|" + getVehicleSold().getType() + "|" + getVehicleSold().getColor()
                + "|" + getVehicleSold().getMiles() + "|" + getVehicleSold().getPrice()
                + "|" + getExpectedEndingValue() + "|" + getLeaseFee() + "|" + getTotalPrice()
                + "|" + getMonthlyPayment();
    }
}
