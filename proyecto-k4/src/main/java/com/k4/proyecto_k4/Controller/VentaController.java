package com.k4.proyecto_k4.Controller;

import com.k4.proyecto_k4.Service.VentaService;
import com.k4.proyecto_k4.dto.request.VentasRequestDto;
import com.k4.proyecto_k4.dto.response.VentasResponseDto;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/venta")
@RequiredArgsConstructor
public class VentaController {
    private final VentaService ventaService;

    @PostMapping
    public ResponseEntity<VentasResponseDto> crear(@Valid @RequestBody VentasRequestDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ventaService.guardar(dto));
    }

    @GetMapping
    public ResponseEntity<List<VentasResponseDto>> listar() {
        return ResponseEntity.ok(ventaService.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<VentasResponseDto> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(ventaService.buscarId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<VentasResponseDto> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody VentasRequestDto dto) {
        return ResponseEntity.ok(ventaService.actualizar(dto, id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        ventaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
