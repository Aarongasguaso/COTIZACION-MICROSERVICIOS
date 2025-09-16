package com.cotizacionsa.cotizacion_proyecto.service;

import com.cotizacionsa.cotizacion_proyecto.model.Cliente;
import com.cotizacionsa.cotizacion_proyecto.repository.ClienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClienteService {

    private final ClienteRepository repository;

    public ClienteService(ClienteRepository repository) {
        this.repository = repository;
    }

    // ✅ Listar todos los clientes
    public List<Cliente> listar() {
        return repository.findAll();
    }

    // ✅ Buscar cliente por ID
    public Optional<Cliente> obtenerPorId(Long id) {
        return repository.findById(id);
    }

    // ✅ Guardar cliente
    public Cliente guardar(Cliente cliente) {
        return repository.save(cliente);
    }

    // ✅ Actualizar cliente
    public Optional<Cliente> actualizar(Long id, Cliente clienteDetalles) {
        return repository.findById(id).map(cliente -> {
            cliente.setNombre(clienteDetalles.getNombre());
            cliente.setEmail(clienteDetalles.getEmail());
            cliente.setTelefono(clienteDetalles.getTelefono());
            return repository.save(cliente);
        });
    }

    // ✅ Eliminar cliente
    public boolean eliminar(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }
}
