package com.example.pro_2_iii.repository;

import com.example.pro_2_iii.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// Fíjate que dice 'interface', no 'class'
// <Producto, Long> significa: Manejo la entidad 'Producto' y su ID es tipo 'Long'
@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {
    // ¡NO NECESITAS ESCRIBIR NADA MÁS!
    // JpaRepository ya trae .save(), .findAll(), .findById(), .delete() hechos por dentro.
}
