package com.carrental.controller;

import com.carrental.model.Car;
import com.carrental.service.CarService;
import com.carrental.service.UserService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class CarController {
	@Autowired
	private UserService userService;
    @Autowired
    private CarService carService;

    @GetMapping("/cars")
    public String listCars(Model model) {
        model.addAttribute("cars", carService.getAvailableCars());
        return "car_list";
    }

    @GetMapping("/car/add")
    public String showAddCarForm(Model model) {
        model.addAttribute("car", new Car());
        return "car_form";
    }

    @PostMapping("/car/add")
    public String addCar(Car car, Authentication authentication) {
        car.setOwner(userService.findByUsername(authentication.getName()));
        carService.addCar(car);
        return "redirect:/cars";
    }
}