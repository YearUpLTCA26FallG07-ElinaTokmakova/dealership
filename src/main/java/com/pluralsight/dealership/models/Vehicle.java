package com.pluralsight.dealership.models;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Entity
@Table(name="vehicles")
public class Vehicle {

    @Id
    @Column(name = "vehicle_id", length = 17, nullable = false)
    private String vin;

    @Column(name = "year")
    private int year;

    @Column(name = "make")
    private String make;

    @Column(name = "model")
    private String model;

    @Column(name = "type")
    private String type; // car, truck, etc.

    @Column(name = "color")
    private String color;

    @Column(name = "miles")
    private int miles;

    @Column(name = "price")
    private BigDecimal price;

    public Vehicle() {
    }

    public Vehicle(String vin, int year, String make, String model, String type, String color, int miles, BigDecimal price) {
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

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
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

    public int getOdometer() {
        return miles;
    }

    public void setOdometer(int miles) {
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
                + "|" + getType() + "|" + getColor() + "|" + getOdometer() + "|" + getPrice();
    }
}