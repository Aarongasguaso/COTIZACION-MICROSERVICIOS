package com.cotizacionsa.cotizacion_proyecto.service;

import com.cotizacionsa.cotizacion_proyecto.model.Producto;
import com.cotizacionsa.cotizacion_proyecto.repository.ProductoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductoService {

    private final ProductoRepository repository;

    public ProductoService(ProductoRepository repository) {
        this.repository = repository;
    }

    // ✅ Listar todos los productos
    public List<Producto> listar() {
        return repository.findAll();
    }

    // ✅ Guardar producto
    public Producto guardar(Producto producto) {
        return repository.save(producto);
    }

    // ✅ Buscar producto por ID
    public Optional<Producto> obtenerPorId(Long id) {
        return repository.findById(id);
    }

    // ✅ Actualizar producto (solo actualiza si existe)
    public Optional<Producto> actualizar(Long id, Producto productoDetalles) {
        return repository.findById(id).map(producto -> {
            // Validamos cada campo, así evitas sobreescribir con null si no lo mandas en el JSON
            if (productoDetalles.getNombre() != null) {
                producto.setNombre(productoDetalles.getNombre());
            }
            if (productoDetalles.getPrecio() != null) {
                producto.setPrecio(productoDetalles.getPrecio());
            }
            if (productoDetalles.getStock() != null) {
                producto.setStock(productoDetalles.getStock());
            }

            return repository.save(producto);
        });
    }

    // ✅ Eliminar producto (retorna true si se eliminó, false si no existe)
    public boolean eliminar(Long id) {
        return repository.findById(id).map(producto -> {
            repository.delete(producto);
            return true;
        }).orElse(false);
    }
}
