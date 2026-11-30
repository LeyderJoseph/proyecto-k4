package com.k4.proyecto_k4.mapper;

import com.k4.proyecto_k4.dto.request.VentasRequestDto;
import com.k4.proyecto_k4.dto.response.VentasResponseDto;
import com.k4.proyecto_k4.model.Venta;
import org.springframework.stereotype.Component;

@Component

public class VentaMapper {

    public Venta dtoToEntity(VentasRequestDto dto) {
        if (dto == null) return null;
        Venta v = new Venta();
        v.setTotal(dto.total());
        v.setCliente(dto.cliente());
        v.setVueltos(dto.vueltos());
        return v;
    }

    public VentasResponseDto entityToDto(Venta venta) {
        if (venta == null) return null;
        return new VentasResponseDto(
                venta.getId(),
                venta.getTotal(),
                venta.getCliente(),
                venta.getVueltos()
        );
    }

    public void updateEntityFromDto(VentasRequestDto dto, Venta v) {
        if (dto == null || v == null) return;
        v.setTotal(dto.total());
        v.setCliente(dto.cliente());
        v.setVueltos(dto.vueltos());
    }

}
