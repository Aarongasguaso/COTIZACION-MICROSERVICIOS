package com.cotizacionsa.cotizacion_proyecto.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.ArrayList;
import java.util.List;

public class CotizacionRequestDTO {

    @NotNull(message = "clienteId no puede ser null")
    private Long clienteId;

    @Size(min = 1, message = "Debe incluir al menos un producto")
    private List<ProductoCantidadDTO> productos = new ArrayList<>(); // lista inicializada

    public CotizacionRequestDTO() {}

    public Long getClienteId() {
        return clienteId;
    }

    public void setClienteId(Long clienteId) {
        this.clienteId = clienteId;
    }

    public List<ProductoCantidadDTO> getProductos() {
        return productos;
    }

    public void setProductos(List<ProductoCantidadDTO> productos) {
        this.productos = productos;
    }

    public static class ProductoCantidadDTO {
        private Long productoId;
        private Integer cantidad;

        public ProductoCantidadDTO() {}

        public Long getProductoId() {
            return productoId;
        }

        public void setProductoId(Long productoId) {
            this.productoId = productoId;
        }

        public Integer getCantidad() {
            return cantidad;
        }

        public void setCantidad(Integer cantidad) {
            this.cantidad = cantidad;
        }
    }
}
