package com.k4.proyecto_k4.repository;


import com.k4.proyecto_k4.model.DetalleVenta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DetalleVentaRepository extends JpaRepository<DetalleVenta, Long> {
    boolean existsByProductoId(Long Id);
    boolean existsByVentaId (Long Id);
    // El CRUD básico (save, findById, findAll, deleteById, etc.) viene incluido en JpaRepository.
}
