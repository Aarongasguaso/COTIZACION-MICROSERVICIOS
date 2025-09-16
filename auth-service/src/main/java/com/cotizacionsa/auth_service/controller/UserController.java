package com.cotizacionsa.auth_service.controller;

import com.cotizacionsa.auth_service.model.User;
import com.cotizacionsa.auth_service.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;
    private final PasswordEncoder passwordEncoder;

    // ✅ Endpoint de prueba público para confirmar que el controller responde
    @GetMapping("/ping")
    public ResponseEntity<Map<String, String>> ping() {
        return ResponseEntity.ok(Map.of("message", "UserController activo ✅"));
    }

    // ✅ Obtener todos los usuarios (requiere JWT)
    @GetMapping
    public ResponseEntity<List<User>> getAllUsers() {
        List<User> users = userService.obtenerTodos();
        if (users.isEmpty()) {
            return ResponseEntity.ok().body(List.of());
        }
        return ResponseEntity.ok(users);
    }

    // ✅ Obtener un usuario por ID (requiere JWT)
    @GetMapping("/{id}")
    public ResponseEntity<?> getUserById(@PathVariable Long id) {
        try {
            User user = userService.obtenerPorId(id);
            return ResponseEntity.ok(user);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(404).body(Map.of("error", "Usuario no encontrado con ID: " + id));
        }
    }

    // ✅ Eliminar usuario por ID (requiere JWT)
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Long id) {
        try {
            userService.eliminarPorId(id);
            return ResponseEntity.ok(Map.of("message", "Usuario eliminado correctamente"));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(404).body(Map.of("error", "No se pudo eliminar. Usuario no encontrado con ID: " + id));
        }
    }

    // ✅ Actualizar usuario (requiere JWT)
    @PutMapping("/{id}")
    public ResponseEntity<?> updateUser(@PathVariable Long id, @RequestBody User user) {
        try {
            User actualizado = userService.actualizarUsuario(id, user, passwordEncoder);
            return ResponseEntity.ok(actualizado);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(404).body(Map.of("error", "No se pudo actualizar. Usuario no encontrado con ID: " + id));
        }
    }
}
