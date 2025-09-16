package com.cotizacionsa.cotizacion_proyecto.repository;

import com.cotizacionsa.cotizacion_proyecto.model.Cotizacion;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CotizacionRepository extends JpaRepository<Cotizacion, Long> {
}
