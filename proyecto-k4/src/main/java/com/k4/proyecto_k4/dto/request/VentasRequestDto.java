package com.k4.proyecto_k4.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;

public record VentasRequestDto(
        @NotNull(message = "El total no puede ser nulo")
        @Positive(message = "El total debe ser positivo")
        BigDecimal total,
        @NotNull(message = "El cliente no puede ser nulo")
        @Positive(message = "El cliente debe ser positivo")
        Long cliente,
        @NotNull(message = "Los vueltos no pueden ser nulos")
        @PositiveOrZero(message = "Los vueltos deben ser positivos o cero")
        BigDecimal vueltos

) {
}
