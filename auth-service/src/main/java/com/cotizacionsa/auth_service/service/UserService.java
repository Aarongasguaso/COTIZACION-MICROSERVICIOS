package com.cotizacionsa.auth_service.service;

import com.cotizacionsa.auth_service.model.User;
import com.cotizacionsa.auth_service.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class UserService {

    private final UserRepository repository;

    // Registrar un usuario nuevo
    public User registrar(User user, PasswordEncoder passwordEncoder) {
        if (repository.findByUsername(user.getUsername()).isPresent()) {
            throw new IllegalArgumentException("El usuario ya existe: " + user.getUsername());
        }
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return repository.save(user);
    }

    // Buscar usuario por username (para autenticación)
    public User buscarPorUsername(String username) {
        return repository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado: " + username));
    }

    public boolean existePorUsername(String username) {
        return repository.findByUsername(username).isPresent();
    }

    // Obtener todos los usuarios
    public List<User> obtenerTodos() {
        return repository.findAll();
    }

    // Obtener usuario por ID
    public User obtenerPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado con ID: " + id));
    }

    // Actualizar usuario
    public User actualizarUsuario(Long id, User userActualizado, PasswordEncoder passwordEncoder) {
        User usuarioExistente = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado con ID: " + id));

        // Actualizar username
        usuarioExistente.setUsername(userActualizado.getUsername());

        // Si viene un password nuevo, encriptarlo
        if (userActualizado.getPassword() != null && !userActualizado.getPassword().isEmpty()) {
            usuarioExistente.setPassword(passwordEncoder.encode(userActualizado.getPassword()));
        }

        // Actualizar role
        usuarioExistente.setRole(userActualizado.getRole());

        return repository.save(usuarioExistente);
    }

    // Eliminar usuario
    public void eliminarPorId(Long id) {
        if (!repository.existsById(id)) {
            throw new IllegalArgumentException("Usuario no encontrado con ID: " + id);
        }
        repository.deleteById(id);
    }
}
