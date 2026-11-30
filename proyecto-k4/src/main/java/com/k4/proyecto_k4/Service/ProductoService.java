package com.k4.proyecto_k4.Service;

import com.k4.proyecto_k4.dto.request.ProductoRequestDto;
import com.k4.proyecto_k4.dto.response.ProductoResponseDto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.util.List;

public interface ProductoService {
    ProductoResponseDto guardar(ProductoRequestDto dto);

    ProductoResponseDto actualizar(ProductoRequestDto dto, Long id);

    List<ProductoResponseDto> listar();

    ProductoResponseDto buscarId(Long id);

    void eliminar(Long id);

    ProductoResponseDto actualizarNombre(Long id, String nuevoNombre);

    // Las funciones que harán uso del contrato en el repository
    List<ProductoResponseDto> filtrarPrecioCompraMayorQue(BigDecimal precio);

    List<ProductoResponseDto> filtrarNombrePrecioVentaMarca(String nombre, BigDecimal precio, String marca);

}

