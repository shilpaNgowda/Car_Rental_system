package com.CRM.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.CRM.model.Car;
import com.CRM.service.CarService;

import java.util.List;

@Controller
@RequestMapping("/cars")
public class CarController {

    @Autowired
    private CarService carService;

    // Show all cars
   
    @GetMapping
    public String getAllCars(Model model) {
        List<Car> cars = carService.getAllCars();
        model.addAttribute("cars", cars);
        return "car-list"; // View for displaying car list
    }

    // Show form for adding a new car
    @GetMapping("/new")
    public String showAddCarForm(Model model) {
        Car car = new Car();
        model.addAttribute("car", car);
        return "car-form"; // View for adding new car
    }

    // Handle form submission for adding a new car
    @PostMapping
    public String saveCar(@ModelAttribute("car") Car car) {
        carService.saveCar(car);
        return "redirect:/cars";
    }

    // Show form for editing an existing car
    @GetMapping("/edit/{id}")
    public String showEditCarForm(@PathVariable("id") Long id, Model model) {
        Car car = carService.getCarById(id);
        model.addAttribute("car", car);
        return "car-form"; // View for editing car
    }

    // Handle form submission for updating an existing car
    @PostMapping("/{id}")
    public String updateCar(@PathVariable("id") Long id, @ModelAttribute("car") Car car) {
        carService.updateCar(id, car);
        return "redirect:/cars";
    }

    // Handle request for deleting a car
    @GetMapping("/delete/{id}")
    public String deleteCar(@PathVariable("id") Long id) {
        carService.deleteCar(id);
        return "redirect:/cars";
    }
}

