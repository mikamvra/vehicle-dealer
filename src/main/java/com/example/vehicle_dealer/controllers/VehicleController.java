package com.example.vehicle_dealer.controllers;


import com.example.vehicle_dealer.entities.Vehicle;
import com.example.vehicle_dealer.services.VehicleService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.swing.text.LayoutQueue;
import java.util.List;

@RestController
@RequestMapping("/api/vehicles")

public class VehicleController {
    private VehicleService vehicleService;

    @Autowired
    public VehicleController(VehicleService vehicleService){ this.vehicleService = vehicleService;}

    @GetMapping
    public ResponseEntity<List<Vehicle>> getAllVehicle(
            @RequestParam(required = false) Double minPrice,
            @RequestParam(required = false) Double maxPrice){
        List<Vehicle> vehicles = vehicleService.getVehiclesByPrice(minPrice, maxPrice);
        return new ResponseEntity<>(vehicles, HttpStatus.OK);
    }
    @PostMapping
    public ResponseEntity<Vehicle> addVehicle(@RequestBody @Valid Vehicle vehicle){
        Vehicle newVehicle = vehicleService.addVehicle(vehicle);
        return  new ResponseEntity<>(newVehicle, HttpStatus.CREATED);
    }
    @PutMapping("/{id}")
    public  ResponseEntity<Vehicle> updateVehicle(@RequestBody @Valid Vehicle vehicle, @PathVariable Long id) {
        Vehicle updateVehicle = this.vehicleService.update(id, vehicle);
        if (updateVehicle == null){
            return  new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }else {
            return new ResponseEntity<>(updateVehicle, HttpStatus.OK);
        }
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteVehicle (@PathVariable Long id){
        boolean deleted = this.vehicleService.delete(id);
        if (!deleted){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        else {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
    }

}
