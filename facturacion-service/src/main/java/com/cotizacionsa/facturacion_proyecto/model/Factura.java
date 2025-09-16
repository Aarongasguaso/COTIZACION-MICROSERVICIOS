package com.cotizacionsa.facturacion_proyecto.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "facturas")
public class Factura {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long clienteId;   // referencia al cliente
    private Long cotizacionId; // referencia a la cotización
    private Double total;
    private LocalDateTime fecha;

    public Factura() {}

    public Factura(Long clienteId, Long cotizacionId, Double total, LocalDateTime fecha) {
        this.clienteId = clienteId;
        this.cotizacionId = cotizacionId;
        this.total = total;
        this.fecha = fecha;
    }

    // getters y setters
    public Long getId() { return id; }
    public Long getClienteId() { return clienteId; }
    public void setClienteId(Long clienteId) { this.clienteId = clienteId; }

    public Long getCotizacionId() { return cotizacionId; }
    public void setCotizacionId(Long cotizacionId) { this.cotizacionId = cotizacionId; }

    public Double getTotal() { return total; }
    public void setTotal(Double total) { this.total = total; }

    public LocalDateTime getFecha() { return fecha; }
    public void setFecha(LocalDateTime fecha) { this.fecha = fecha; }
}
