package com.carrental.service;

import com.carrental.model.Car;
import com.carrental.repository.CarRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CarService {
    @Autowired
    private CarRepository carRepository;

    public Car addCar(Car car) {
        car.setAvailability(true);
        return carRepository.save(car);
    }

    public List<Car> getAvailableCars() {
        return carRepository.findByAvailabilityTrue();
    }

    public void updateCarAvailability(Long carId, boolean availability) {
        Car car = carRepository.findById(carId).orElseThrow();
        car.setAvailability(availability);
        carRepository.save(car);
    }
}