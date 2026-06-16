package com.example.vehicle_dealer.services;

import com.example.vehicle_dealer.entities.Vehicle;
import com.example.vehicle_dealer.repositories.VehicleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class VehicleService {

    private VehicleRepository vehicleRepository;

    @Autowired
    public VehicleService(VehicleRepository vehicleRepository) {
        this.vehicleRepository = vehicleRepository;
    }

    public List<Vehicle> getVehiclesByPrice(Double minPrice, Double maxPrice) {
        if (minPrice != null && maxPrice != null) {
            return vehicleRepository.findByPriceBetween(minPrice, maxPrice);
        }
        return vehicleRepository.findAll();
    }
    public Vehicle addVehicle(Vehicle vehicle) {
        return vehicleRepository.save(vehicle);
    }
    public Vehicle update(Long id, Vehicle vehicle) {
        Optional<Vehicle> updateVehicle = vehicleRepository.findById(id);

        if (updateVehicle.isEmpty()){
            return null;
        }
        Vehicle vehicleToUpdate = updateVehicle.get();
        vehicleToUpdate.setVin(vehicle.getVin());
        vehicleToUpdate.setMake(vehicle.getMake());
        vehicleToUpdate.setModel(vehicle.getModel());
        vehicleToUpdate.setYear(vehicle.getYear());
        vehicleToUpdate.setColor(vehicle.getColor());
        vehicleToUpdate.setOdometer(vehicle.getOdometer());
        vehicleToUpdate.setPrice(vehicle.getPrice());

        vehicleRepository.save(vehicleToUpdate);
        return vehicleToUpdate;
    }
    public boolean delete(Long id){
        Optional<Vehicle> vehicleToDelete = vehicleRepository.findById(id);

        if (vehicleToDelete.isEmpty()){
            return false;
        }
        vehicleRepository.delete(vehicleToDelete.get());
        return true;
    }

}
