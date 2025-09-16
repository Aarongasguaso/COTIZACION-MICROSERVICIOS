package com.cotizacionsa.cotizacion_proyecto.repository;

import com.cotizacionsa.cotizacion_proyecto.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoRepository extends JpaRepository<Producto, Long> {
}
