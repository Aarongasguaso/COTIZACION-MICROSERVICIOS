package com.cotizacionsa.cotizacion_proyecto;

// ...código existente...
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PruebaController {

    @GetMapping("/")
    public String home() {
        return "¡API Cotización funcionando!";
    }
}
