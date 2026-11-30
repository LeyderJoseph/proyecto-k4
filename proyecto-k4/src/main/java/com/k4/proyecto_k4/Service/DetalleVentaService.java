package com.k4.proyecto_k4.Service;

import com.k4.proyecto_k4.dto.request.DetalleVentaRequestDto;
import com.k4.proyecto_k4.dto.response.DetalleVentaResponseDto;

import java.util.List;

public interface DetalleVentaService {
    DetalleVentaResponseDto guardar(DetalleVentaRequestDto dto);
    DetalleVentaResponseDto actualizar(DetalleVentaRequestDto dto, Long id);
    void eliminar(Long id);
    List<DetalleVentaResponseDto> listar();
    DetalleVentaResponseDto buscarId(Long id);
}
