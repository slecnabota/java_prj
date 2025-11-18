package com.packt.cardatabase.dto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CarDTO(
        Long id,
        @NotBlank String brand,
        @NotBlank String model,
        String color,
        @NotBlank String registrationNumber,
        @NotNull int modelYear,
        @NotNull int price,
        Long ownerId
) {}