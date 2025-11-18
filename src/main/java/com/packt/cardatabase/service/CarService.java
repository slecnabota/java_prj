package com.packt.cardatabase.service;

import com.packt.cardatabase.dto.CarDTO;
import java.util.List;

public interface CarService {
    List<CarDTO> getAllCars();
    CarDTO getCarById(Long id);

    CarDTO createCar(CarDTO dto);
    CarDTO updateCar(Long id, CarDTO dto);
    void deleteCar(Long id);

    List<CarDTO> getCarsByColor(String color);
}