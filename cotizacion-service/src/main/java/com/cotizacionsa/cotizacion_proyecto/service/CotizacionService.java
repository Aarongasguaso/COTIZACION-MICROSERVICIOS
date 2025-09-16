package com.cotizacionsa.cotizacion_proyecto.service;

import com.cotizacionsa.cotizacion_proyecto.dto.CotizacionRequestDTO;
import com.cotizacionsa.cotizacion_proyecto.dto.CotizacionRequestDTO.ProductoCantidadDTO;
import com.cotizacionsa.cotizacion_proyecto.dto.ProductoDTO;
import com.cotizacionsa.cotizacion_proyecto.model.Cotizacion;
import com.cotizacionsa.cotizacion_proyecto.repository.CotizacionRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;

@Service
public class CotizacionService {

    private final CotizacionRepository repository;
    private final RestTemplate restTemplate;

    public CotizacionService(CotizacionRepository repository) {
        this.repository = repository;
        this.restTemplate = new RestTemplate();
    }

    public List<Cotizacion> listar() {
        return repository.findAll();
    }

    public Cotizacion buscarPorId(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Cotizacion guardar(CotizacionRequestDTO request) {
        if (request.getClienteId() == null) {
            throw new IllegalArgumentException("clienteId no puede ser null");
        }

        List<ProductoCantidadDTO> productos = request.getProductos() != null ? request.getProductos() : new ArrayList<>();

        Cotizacion cotizacion = new Cotizacion();
        cotizacion.setClienteId(request.getClienteId());

        List<Long> productoIds = new ArrayList<>();
        double total = 0.0;

        for (ProductoCantidadDTO pc : productos) {
            try {
                String url = "http://localhost:8080/productos/" + pc.getProductoId();
                ProductoDTO productoDTO = restTemplate.getForObject(url, ProductoDTO.class);

                if (productoDTO != null && productoDTO.getPrecio() != null) {
                    productoIds.add(productoDTO.getId());
                    total += productoDTO.getPrecio() * pc.getCantidad();
                }
            } catch (Exception e) {
                System.err.println("Error al obtener producto " + pc.getProductoId() + ": " + e.getMessage());
            }
        }

        cotizacion.setProductoIds(productoIds);
        cotizacion.setTotal(total);

        return repository.save(cotizacion);
    }

    public Cotizacion actualizar(Long id, CotizacionRequestDTO request) {
        Cotizacion cotizacion = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cotización no encontrada"));

        if (request.getClienteId() != null) {
            cotizacion.setClienteId(request.getClienteId());
        }

        List<ProductoCantidadDTO> productos = request.getProductos() != null ? request.getProductos() : new ArrayList<>();

        List<Long> productoIds = new ArrayList<>();
        double total = 0.0;

        for (ProductoCantidadDTO pc : productos) {
            try {
                String url = "http://localhost:8080/productos/" + pc.getProductoId();
                ProductoDTO productoDTO = restTemplate.getForObject(url, ProductoDTO.class);

                if (productoDTO != null && productoDTO.getPrecio() != null) {
                    productoIds.add(productoDTO.getId());
                    total += productoDTO.getPrecio() * pc.getCantidad();
                }
            } catch (Exception e) {
                System.err.println("Error al obtener producto " + pc.getProductoId() + ": " + e.getMessage());
            }
        }

        cotizacion.setProductoIds(productoIds);
        cotizacion.setTotal(total);

        return repository.save(cotizacion);
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }

    public void eliminarProductoDeCotizacion(Long cotizacionId, Long productoId) {
        Cotizacion cotizacion = repository.findById(cotizacionId)
                .orElseThrow(() -> new RuntimeException("Cotización no encontrada"));

        List<Long> productos = cotizacion.getProductoIds();
        if (!productos.remove(productoId)) {
            throw new RuntimeException("Producto no encontrado en la cotización");
        }

        double total = 0;
        for (Long pid : productos) {
            try {
                String url = "http://localhost:8080/productos/" + pid;
                ProductoDTO productoDTO = restTemplate.getForObject(url, ProductoDTO.class);
                if (productoDTO != null && productoDTO.getPrecio() != null) {
                    total += productoDTO.getPrecio();
                }
            } catch (Exception e) {
                System.err.println("Error al obtener producto " + pid + ": " + e.getMessage());
            }
        }

        cotizacion.setProductoIds(productos);
        cotizacion.setTotal(total);

        repository.save(cotizacion);
    }
}
