package com.packt.cardatabase.dto;

import jakarta.validation.constraints.NotBlank;
import java.util.List;

public record OwnerDTO(
        Long id,
        @NotBlank String firstName,
        @NotBlank String lastname,
        List<Long> carIds
) {}