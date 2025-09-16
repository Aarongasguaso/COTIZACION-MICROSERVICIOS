package com.cotizacionsa.facturacion_proyecto.service;

import com.cotizacionsa.facturacion_proyecto.model.Factura;
import com.cotizacionsa.facturacion_proyecto.repository.FacturaRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class FacturaService {

    private final FacturaRepository repository;

    public FacturaService(FacturaRepository repository) {
        this.repository = repository;
    }

    public List<Factura> listar() {
        return repository.findAll();
    }

    public Factura obtenerPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Factura no encontrada"));
    }

    public Factura guardar(Long clienteId, Long cotizacionId, Double total) {
        Factura factura = new Factura(clienteId, cotizacionId, total, LocalDateTime.now());
        return repository.save(factura);
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}
