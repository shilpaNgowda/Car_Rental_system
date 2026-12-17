package com.CRM.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.CRM.model.Car;
import com.CRM.repository.CarRepository;

import java.util.List;
import java.util.Optional;

@Service
public class CarService {

    @Autowired
    private CarRepository carRepository;

    // Retrieve all cars
    public List<Car> getAllCars() {
        return carRepository.findAll();
    }

    // Save a new car
    public void saveCar(Car car) {
        carRepository.save(car);
    }

    // Retrieve car by ID
    public Car getCarById(Long id) {
        Optional<Car> optionalCar = carRepository.findById(id);
        return optionalCar.orElse(null); // return null if car not found
    }

    // Update an existing car
    public void updateCar(Long id, Car updatedCar) {
        Optional<Car> existingCar = carRepository.findById(id);
        if (existingCar.isPresent()) {
            Car car = existingCar.get();
            car.setMake(updatedCar.getMake());
            car.setModel(updatedCar.getModel());
            car.setYear(updatedCar.getYear());
            car.setPricePerDay(updatedCar.getPricePerDay());
            car.setAvailability(updatedCar.isAvailability());
            carRepository.save(car); // Save updated car back to the database
        }
    }

    // Delete a car by ID
    public void deleteCar(Long id) {
        carRepository.deleteById(id);
    }
}

