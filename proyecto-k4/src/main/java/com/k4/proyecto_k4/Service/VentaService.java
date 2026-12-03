package com.k4.proyecto_k4.Service;

import com.k4.proyecto_k4.dto.request.VentasRequestDto;
import com.k4.proyecto_k4.dto.response.VentasResponseDto;

import java.util.List;

public interface VentaService {
    VentasResponseDto guardar(VentasRequestDto dto);
    VentasResponseDto actualizar(VentasRequestDto dto, Long id);
    List<VentasResponseDto> listar();
    VentasResponseDto buscarId(Long id);
    void eliminar(Long id);
}
