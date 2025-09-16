package com.cotizacionsa.facturacion_proyecto.controller;

import com.cotizacionsa.facturacion_proyecto.model.Factura;
import com.cotizacionsa.facturacion_proyecto.service.FacturaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/facturas")
public class FacturaController {

    private final FacturaService service;

    public FacturaController(FacturaService service) {
        this.service = service;
    }

    // Listar facturas
    @GetMapping
    public List<Factura> listar() {
        return service.listar();
    }

    // Obtener factura por ID
    @GetMapping("/{id}")
    public ResponseEntity<Factura> obtenerPorId(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(service.obtenerPorId(id));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // Crear factura
    @PostMapping
    public Factura guardar(@RequestParam Long clienteId,
                           @RequestParam Long cotizacionId,
                           @RequestParam Double total) {
        return service.guardar(clienteId, cotizacionId, total);
    }

    // Eliminar factura
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        try {
            service.eliminar(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
