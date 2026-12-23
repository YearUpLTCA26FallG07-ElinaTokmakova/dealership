package com.pluralsight.dealership.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;

@Entity
@Table(name="vehicles")
public class Vehicle {

    @Id
    @Column(name = "vin", nullable = false)
//    @NotBlank(message = "VIN is required")
//    @Size(min = 17, max = 17, message = "VIN must have 17 characters")
    private String vin;

    @Column(name = "year", nullable = false)
    private Integer year;

    @Column(name = "make", nullable = false)
    private String make;

    @Column(name = "model", nullable = false)
    private String model;

    @Column(name = "type", nullable = false)
    private String type; // car, truck, etc.

    @Column(name = "color", nullable = false)
    private String color;

    @Column(name = "miles", nullable = false)
    private Integer miles;

    @Column(name = "price", nullable = false)
    private BigDecimal price;

    @JsonCreator
    public Vehicle() {
    }

    public Vehicle(String vin, Integer year, String make, String model, String type, String color, int miles, BigDecimal price) {
        this.vin = vin;
        this.year = year;
        this.make = make;
        this.model = model;
        this.type = type;
        this.color = color;
        this.miles = miles;
        this.price = price.setScale(2, RoundingMode.HALF_UP);
    }

    public String getVin() {
        return vin;
    }

    public void setVin(String vin) {
        this.vin = vin;
    }

    public Integer getYear() {
        return year;
    }

    public void setYear(Integer year) {
        this.year = year;
    }

    public String getMake() {
        return make;
    }

    public void setMake(String make) {
        this.make = make;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public Integer getMiles() {
        return miles;
    }

    public void setMiles(Integer miles) {
        this.miles = miles;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return String.format("""
                ║ %-5s ║ %-4d ║ %-13s ║ %-14s ║ %-8s ║ %-9s ║ %10d ║ %11.2f ║""",
                vin, year, make, model, type, color, miles, price);
    }

    // use for adding new vehicles to .csv file
    public String toEncodedString(){
        return "\n" + getVin() + "|" + getYear() + "|" + getMake() + "|" + getModel()
                + "|" + getType() + "|" + getColor() + "|" + getMiles() + "|" + getPrice();
    }
}