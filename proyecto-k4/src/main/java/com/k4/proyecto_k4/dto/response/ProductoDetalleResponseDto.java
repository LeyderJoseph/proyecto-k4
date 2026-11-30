package com.k4.proyecto_k4.dto.response;

import java.math.BigDecimal;

public record ProductoDetalleResponseDto(
        Long id,
        String nombre,
        String marca,
        BigDecimal precioVenta
) {
}

