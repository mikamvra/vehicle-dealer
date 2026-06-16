package com.example.vehicle_dealer.repositories;


import com.example.vehicle_dealer.entities.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VehicleRepository extends JpaRepository <Vehicle, Long> {
    List<Vehicle> findByPriceBetween(double minPrice, double maxPrice);
}
