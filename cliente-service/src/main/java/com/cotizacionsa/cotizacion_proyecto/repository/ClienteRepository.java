package com.cotizacionsa.cotizacion_proyecto.repository;

import com.cotizacionsa.cotizacion_proyecto.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Long> {
    // Opcional: métodos extra, por ejemplo:
    // Optional<Cliente> findByEmail(String email);
}
