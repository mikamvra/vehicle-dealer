package com.example.vehicle_dealer.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "vehicle")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Vehicle {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank(message = "VIN is required")
    @Size(min = 5, max = 5, message = "VIN must be 5 numbers")
    @Column(nullable = false, length = 5)
    private String vin;

    @NotBlank(message = "Make is required")
    @Size(min = 1, max = 200, message = "Make must be between 1 and 200 characters")
    @Column(nullable = false, length = 200)
    private String make;

    @NotBlank(message = "Model is required")
    @Size(min = 1, max = 200, message = "Model must be between 1 and 200 characters")
    @Column(nullable = false, length = 200)
    private String model;

    @NotBlank(message = "Year is required")
    @Size(min = 4, max = 4, message = "Year type must be 4 characters")
    @Column(nullable = false, length = 4)
    private String year;

    @NotBlank(message = "Color is required")
    @Size(min = 1, max = 200, message = "Color must be between 1 and 200 characters")
    @Column(nullable = false, length = 200)
    private String color;

    @NotBlank(message = "Odometer is required")
    @Positive(message = "Runtime must be a positive number")
    @Column(nullable = false, length = 10)
    private Double odometer;

    @NotBlank(message = "price is required")
    @Positive(message = "Runtime must be a positive number")
    @Column(nullable = false, length = 10)
    private double price;
}
