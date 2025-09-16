package com.cotizacionsa.cotizacion_proyecto.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "cotizacion")
public class Cotizacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "cliente_id", nullable = false)
    private Long clienteId; // Solo guardamos el ID del cliente

    @ElementCollection
    @CollectionTable(
        name = "cotizacion_productos",
        joinColumns = @JoinColumn(name = "cotizacion_id")
    )
    @Column(name = "producto_id")
    private List<Long> productoIds = new ArrayList<>(); // Solo guardamos los IDs de productos

    @Column(nullable = false)
    private Double total = 0.0;

    // --- Getters y Setters ---
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getClienteId() {
        return clienteId;
    }

    public void setClienteId(Long clienteId) {
        this.clienteId = clienteId;
    }

    public List<Long> getProductoIds() {
        return productoIds;
    }

    public void setProductoIds(List<Long> productoIds) {
        this.productoIds = productoIds;
    }

    public Double getTotal() {
        return total;
    }

    public void setTotal(Double total) {
        this.total = total;
    }
}
