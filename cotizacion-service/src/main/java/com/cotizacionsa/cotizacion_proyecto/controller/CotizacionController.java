package com.cotizacionsa.cotizacion_proyecto.controller;

import com.cotizacionsa.cotizacion_proyecto.dto.CotizacionRequestDTO;
import com.cotizacionsa.cotizacion_proyecto.dto.CotizacionResponseDTO;
import com.cotizacionsa.cotizacion_proyecto.model.Cotizacion;
import com.cotizacionsa.cotizacion_proyecto.service.CotizacionService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/cotizaciones")
public class CotizacionController {

    private final CotizacionService service;

    public CotizacionController(CotizacionService service) {
        this.service = service;
    }

    @GetMapping
    public List<CotizacionResponseDTO> listar() {
        return service.listar().stream()
                .map(CotizacionResponseDTO::fromModel)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CotizacionResponseDTO> obtenerPorId(@PathVariable Long id) {
        Cotizacion cotizacion = service.buscarPorId(id);
        if (cotizacion != null) {
            return ResponseEntity.ok(CotizacionResponseDTO.fromModel(cotizacion));
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<CotizacionResponseDTO> guardar(@Valid @RequestBody CotizacionRequestDTO request) {
        try {
            Cotizacion cotizacion = service.guardar(request);
            return ResponseEntity.ok(CotizacionResponseDTO.fromModel(cotizacion));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<CotizacionResponseDTO> actualizar(@PathVariable Long id,
                                                            @Valid @RequestBody CotizacionRequestDTO request) {
        try {
            Cotizacion cotizacion = service.actualizar(id, request);
            return ResponseEntity.ok(CotizacionResponseDTO.fromModel(cotizacion));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        try {
            service.eliminar(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{cotizacionId}/productos/{productoId}")
    public ResponseEntity<Void> eliminarProducto(@PathVariable Long cotizacionId,
                                                 @PathVariable Long productoId) {
        try {
            service.eliminarProductoDeCotizacion(cotizacionId, productoId);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
