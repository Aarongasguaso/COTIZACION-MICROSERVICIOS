package com.cotizacionsa.facturacion_proyecto.repository;

import com.cotizacionsa.facturacion_proyecto.model.Factura;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FacturaRepository extends JpaRepository<Factura, Long> {
}
