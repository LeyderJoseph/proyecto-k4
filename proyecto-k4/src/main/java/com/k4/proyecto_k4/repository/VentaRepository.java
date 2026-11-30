package com.k4.proyecto_k4.repository;

import com.k4.proyecto_k4.model.Venta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VentaRepository extends JpaRepository<Venta, Long> {
    // El CRUD básico (save, findById, findAll, deleteById, etc.) viene incluido en JpaRepository.
}