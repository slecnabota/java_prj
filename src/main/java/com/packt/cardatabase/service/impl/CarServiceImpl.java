package com.packt.cardatabase.service.impl;

import com.packt.cardatabase.dto.CarDTO;
import com.packt.cardatabase.entity.Car;
import com.packt.cardatabase.entity.Owner;
import com.packt.cardatabase.exception.CarNotFoundException;
import com.packt.cardatabase.exception.OwnerNotFoundException;
import com.packt.cardatabase.repository.CarRepository;
import com.packt.cardatabase.repository.OwnerRepository;
import com.packt.cardatabase.service.CarService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CarServiceImpl implements CarService {
    private final CarRepository carRepository;
    private final OwnerRepository ownerRepository;

    private CarDTO toDto(Car car) {
        Long ownerId = car.getOwner() != null ? car.getOwner().getId() : null;

        return new CarDTO(
                car.getId(),
                car.getBrand(),
                car.getModel(),
                car.getColor(),
                car.getRegistrationNumber(),
                car.getModelYear(),
                car.getPrice(),
                ownerId
        );
    }

    private Car toEntity(CarDTO dto) {
        Car.CarBuilder builder = Car.builder()
                .id(dto.id())
                .brand(dto.brand())
                .model(dto.model())
                .color(dto.color())
                .registrationNumber(dto.registrationNumber())
                .modelYear(dto.modelYear())
                .price(dto.price());

        if (dto.ownerId() != null) {
            Owner owner = ownerRepository.findById(dto.ownerId())
                    .orElseThrow(() -> new OwnerNotFoundException(dto.ownerId()));
            builder.owner(owner);
        }

        return builder.build();
    }

    @Override
    public List<CarDTO> getAllCars() {
        return carRepository.findAll().stream()
                .map(this::toDto)
                .toList();
    }
    @Override
    public CarDTO getCarById(Long id) {
        return carRepository.findById(id)
                .map(this::toDto)
                .orElseThrow(() -> new CarNotFoundException(id));
    }

    @Override
    public CarDTO createCar(CarDTO dto) {
        Car saved = carRepository.save(toEntity(dto));
        return toDto(saved);
    }

    @Override
    public CarDTO updateCar(Long id, CarDTO dto) {
        Car car = carRepository.findById(id)
                .orElseThrow(() -> new CarNotFoundException(id));

        car.setBrand(dto.brand());
        car.setModel(dto.model());
        car.setColor(dto.color());
        car.setRegistrationNumber(dto.registrationNumber());
        car.setModelYear(dto.modelYear());
        car.setPrice(dto.price());

        if (dto.ownerId() != null) {
            car.setOwner(
                    ownerRepository.findById(dto.ownerId())
                            .orElseThrow(() -> new OwnerNotFoundException(dto.ownerId()))
            );
        } else {
            car.setOwner(null);
        }

        return toDto(carRepository.save(car));
    }

    @Override
    public void deleteCar(Long id) {
        if (!carRepository.existsById(id)) {
            throw new CarNotFoundException(id);
        }
        carRepository.deleteById(id);
    }

    @Override
    public List<CarDTO> getCarsByColor(String color) {
        return carRepository.findByColor(color).stream().map(this::toDto).toList();
    }
}
