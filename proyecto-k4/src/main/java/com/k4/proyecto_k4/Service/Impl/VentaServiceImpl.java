package com.k4.proyecto_k4.Service.Impl;

import com.k4.proyecto_k4.Service.VentaService;
import com.k4.proyecto_k4.dto.request.VentasRequestDto;
import com.k4.proyecto_k4.dto.response.VentasResponseDto;
import com.k4.proyecto_k4.mapper.VentaMapper;
import com.k4.proyecto_k4.model.Venta;
import com.k4.proyecto_k4.repository.DetalleVentaRepository;
import com.k4.proyecto_k4.repository.VentaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VentaServiceImpl implements VentaService {
    private final VentaRepository ventaRepository;
    private final DetalleVentaRepository detalleVentaRepository;
    private final VentaMapper ventaMapper;

    @Override
    public VentasResponseDto guardar(VentasRequestDto dto) {
        Venta venta = ventaMapper.dtoToEntity(dto);
        return ventaMapper.entityToDto(ventaRepository.save(venta));
    }

    @Override
    public VentasResponseDto actualizar(VentasRequestDto dto, Long id) {
        Venta venta = buscarEntidad(id);
        ventaMapper.updateEntityFromDto(dto, venta);
        return ventaMapper.entityToDto(ventaRepository.save(venta));
    }

    @Override
    public List<VentasResponseDto> listar() {
        return ventaRepository.findAll().stream().map(ventaMapper::entityToDto).toList();
    }

    @Override
    public VentasResponseDto buscarId(Long id) {
        return ventaMapper.entityToDto(buscarEntidad(id));
    }

    @Override
    public void eliminar(Long id) {
        if (detalleVentaRepository.existsByVentaId(id)) {
            throw new RuntimeException("No se puede eliminar la venta porque tiene detalles asociados");
        }
        ventaRepository.delete(buscarEntidad(id));
    }

    private Venta buscarEntidad(Long id) {
        return ventaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Venta no encontrada"));
    }
}
