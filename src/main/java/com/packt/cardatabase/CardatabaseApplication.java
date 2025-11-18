package com.packt.cardatabase;

import com.packt.cardatabase.entity.AppUser;
import com.packt.cardatabase.entity.Car;
import com.packt.cardatabase.entity.Owner;
import com.packt.cardatabase.repository.AppUserRepository;
import com.packt.cardatabase.repository.CarRepository;
import com.packt.cardatabase.repository.OwnerRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;

@SpringBootApplication
public class CardatabaseApplication implements CommandLineRunner {

    private static final Logger logger = LoggerFactory.getLogger(CardatabaseApplication.class);

    private final CarRepository carRepository;
    private final OwnerRepository ownerRepository;
    private final AppUserRepository userRepository;

    public CardatabaseApplication(CarRepository carRepository, OwnerRepository ownerRepository, AppUserRepository userRepository) {
        this.carRepository = carRepository;
        this.ownerRepository = ownerRepository;
        this.userRepository = userRepository;
    }

    public static void main(String[] args) {
        SpringApplication.run(CardatabaseApplication.class, args);
        logger.info("Cardatabase application started successfully");
    }

    @Override
    public void run(String... args) {
        PasswordEncoder encoder = new BCryptPasswordEncoder();

        Owner owner1 = Owner.builder()
                .firstName("John")
                .lastName("Johnson")
                .build();

        Owner owner2 = Owner.builder()
                .firstName("Mary")
                .lastName("Robinson")
                .build();

        ownerRepository.saveAll(List.of(owner1, owner2));

        List<Car> cars = List.of(
                Car.builder()
                        .brand("Ford")
                        .model("Mustang")
                        .color("Red")
                        .registrationNumber("ADF-1121")
                        .modelYear(2023)
                        .price(59000)
                        .owner(owner1)
                        .build(),
                Car.builder()
                        .brand("Toyota")
                        .model("Prius")
                        .color("Silver")
                        .registrationNumber("KKO-0212")
                        .modelYear(2022)
                        .price(39000)
                        .owner(owner2)
                        .build(),
                Car.builder()
                        .brand("Tesla")
                        .model("Model 3")
                        .color("Black")
                        .registrationNumber("TES-9999")
                        .modelYear(2024)
                        .price(89000)
                        .owner(owner1)
                        .build()
        );
        carRepository.saveAll(cars);

        userRepository.findByUsername("admin").or(() ->
                java.util.Optional.of(userRepository.save(
                        AppUser.builder()
                                .username("admin")
                                .password(encoder.encode("Test!Pass88"))
                                .role("ADMIN")
                                .build()
                ))
        );

        userRepository.findByUsername("user").or(() ->
                java.util.Optional.of(userRepository.save(
                        AppUser.builder()
                                .username("user")
                                .password(encoder.encode("user"))
                                .role("USER")
                                .build()
                ))
        );

        logger.info("Default data is initialized");
    }
}