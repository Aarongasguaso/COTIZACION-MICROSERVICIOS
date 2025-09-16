package com.cotizacionsa.cotizacion_proyecto.dto;

import com.cotizacionsa.cotizacion_proyecto.model.Cotizacion;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;

public class CotizacionResponseDTO {

    private Long id;
    private Long clienteId;
    private List<ProductoDTO> productos;
    private Double total;

    public CotizacionResponseDTO() {}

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

    public List<ProductoDTO> getProductos() {
        return productos;
    }

    public void setProductos(List<ProductoDTO> productos) {
        this.productos = productos;
    }

    public Double getTotal() {
        return total;
    }

    public void setTotal(Double total) {
        this.total = total;
    }

    // Helper para convertir modelo a DTO con detalles de productos
    public static CotizacionResponseDTO fromModel(Cotizacion cotizacion) {
        CotizacionResponseDTO dto = new CotizacionResponseDTO();
        dto.setId(cotizacion.getId());
        dto.setClienteId(cotizacion.getClienteId());

        List<ProductoDTO> productos = new ArrayList<>();
        RestTemplate restTemplate = new RestTemplate();

        if (cotizacion.getProductoIds() != null) {
            for (Long pid : cotizacion.getProductoIds()) {
                try {
                    String url = "http://localhost:8080/productos/" + pid;
                    ProductoDTO p = restTemplate.getForObject(url, ProductoDTO.class);

                    if (p != null) {
                        productos.add(p);
                    } else {
                        System.err.println("Producto no encontrado en DTO: ID " + pid);
                        ProductoDTO empty = new ProductoDTO();
                        empty.setId(pid);
                        productos.add(empty);
                    }
                } catch (Exception e) {
                    System.err.println("Error al obtener producto para DTO: ID " + pid + " - " + e.getMessage());
                    ProductoDTO empty = new ProductoDTO();
                    empty.setId(pid);
                    productos.add(empty);
                }
            }
        }

        dto.setProductos(productos);
        dto.setTotal(cotizacion.getTotal());
        return dto;
    }
}
