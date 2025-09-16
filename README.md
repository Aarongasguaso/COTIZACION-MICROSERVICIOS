# Proyecto: Cotizacion-Microservicios

> **Resumen**: Proyecto de microservicios para gestionar cotizaciones (backend en Spring Boot / Maven). Incluye servicios (productos, cotizaciones, auth, clientes, facturación) y un frontend mínimo en HTML+JS para pruebas rápidas.

---

## Estructura recomendada del repositorio
```
Cotizacion-Microservicios/
  auth-service/
  producto-service/
  cotizacion-service/
  cliente-service/
  factura-service/
  frontend/
    index.html
    style.css
  informe/
    Informe_Cotizacion.docx
    Informe_Cotizacion.pdf
  docker-compose.yml
  README.md   
```

---

## Requisitos (local)
- Java 17 (OpenJDK u Oracle JDK)
- Maven 3.8+
- MySQL o PostgreSQL (según tu configuración)
- Docker & Docker Compose (opcional, para desplegar todo)
- Python (opcional, para servir el frontend: `python -m http.server`)
- Postman (para pruebas)

---

## Puertos por defecto (ajusta según `application.properties`)
> Revisa `src/main/resources/application.properties` dentro de cada microservicio para confirmar `server.port`.

- producto-service → `http://localhost:8080`
- cotizacion-service → `http://localhost:8082`
- auth-service → `http://localhost:8086`
- frontend servido en `http://localhost:5500` (cuando uses `python -m http.server 5500`)
- cliente-service → `http://localhost:8081`
- facturacion-service → `http://localhost:8084`
---

## Variables de entorno comunes (ejemplos)
Configura en cada microservicio (o `docker-compose.yml`):
```
DB_HOST=localhost
DB_PORT=3306
DB_USER=root
DB_PASSWORD=tu_password
DB_NAME=nombre_base_de_datos
JWT_SECRET=una_clave_secreta_para_jwt
```

---

## Levantar todo con Docker Compose (si tienes `docker-compose.yml`)
Desde la raíz del proyecto:
```bash
docker-compose up -d
# Ver logs
docker-compose logs -f
```
> Asegúrate que los services y las imágenes en `docker-compose.yml` apunten a los `Dockerfile` correctos de cada microservicio.

---

## Levantar de forma independiente con Maven (desarrollo)
Para cada microservicio (ejemplo: producto-service):
```bash
cd producto-service
mvn clean package
mvn spring-boot:run
# o ejecutar el jar
java -jar target/*.jar
```
Haz lo mismo para `cotizacion-service`, `auth-service`, etc.

---

## Frontend 
La carpeta `frontend/` contiene `index.html` y `style.css`. Para servirlo (recomendado):
```bash
cd frontend
python -m http.server 5500
# Abre en el navegador:
http://localhost:5500
```
En la interfaz edita **Base URL** y **Endpoint** para apuntar a tu servicio (ej. `http://localhost:8082` y `/cotizaciones`).

> Si abres `index.html` por `file://` puede aparecer bloqueo CORS o inconsistencias; sirve siempre con un servidor estático.

---

## Habilitar CORS (muy importante)
Para que el frontend desde `http://localhost:5500` pueda consumir los endpoints, agrega una configuración global CORS en cada microservicio que atienda peticiones desde el navegador (recomendado en cotizacion-service).

**Archivo sugerido** (mover a la ruta correcta según tu `package`):
`src/main/java/com/cotizacionsa/cotizacion_proyecto/config/WebConfig.java`
```java
package com.cotizacionsa.cotizacion_proyecto.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig {

    @Bean
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/**")
                        .allowedOrigins("http://localhost:5500") // frontend
                        .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                        .allowedHeaders("*");
            }
        };
    }
}
```

> **IMPORTANTE**: Verifica que la declaración `package` coincida exactamente con la estructura de carpetas bajo `src/main/java/` (por ejemplo `src/main/java/com/cotizacionsa/cotizacion_proyecto/config/WebConfig.java`). Si obtienes un error que espera `main.java.com...`, probablemente el archivo esté en `src/main/java/main/java/...` por error; mueve el archivo y deja solo `src/main/java/com/...`.

**Alternativa rápida**: anotar el controlador con:
```java
@CrossOrigin(origins = "http://localhost:5500")
@RestController
@RequestMapping("/cotizaciones")
public class CotizacionController {
    // ...
}
```

---

## Endpoints útiles (ejemplos)
Ajusta según tu implementación real (revisa los controladores):
- `GET /productos/{id}` → obtener producto por id
- `GET /cotizaciones` → listar cotizaciones
- `POST /cotizaciones` → crear cotización
- `POST /auth/login` → obtener JWT (si tienes auth-service)
- Swagger UI: `http://localhost:<puerto>/swagger-ui.html` o `/swagger-ui/index.html`

### Ejemplo de cuerpo para crear cotización (POST `/cotizaciones`)
```json
{
  "clientId": 1,
  "items": [
    { "productId": 1, "quantity": 2, "price": 10.00 }
  ],
  "total": 20.00,
  "status": "Borrador"
}
```

---

## Inyectar datos de prueba (SQL)
Si tus cotizaciones refieren productos con `id=1` y `id=1001`, añade estos productos a la tabla `productos`:

**MySQL / PostgreSQL (ejemplo genérico):**
```sql
INSERT INTO productos (id, nombre, precio, stock) VALUES (1, 'Producto demo', 10.00, 50);
INSERT INTO productos (id, nombre, precio, stock) VALUES (1001, 'Producto especial', 25.00, 30);
```

---

## Pruebas con Postman / curl
**Listar cotizaciones**
```bash
curl http://localhost:8082/cotizaciones
```

**Crear cotización (ejemplo)**
```bash
curl -X POST http://localhost:8082/cotizaciones   -H "Content-Type: application/json"   -d '{"clientId":1,"items":[{"productId":1,"quantity":2,"price":10.0}],"total":20.0}'
```

Si los endpoints requieren JWT, añade header `Authorization: Bearer <token>`.

---

## Problemas comunes y soluciones rápidas
- **CORS blocked**: Asegúrate de agregar `WebConfig` o `@CrossOrigin` y reinicia la app.
- **404 producto**: Significa que la llamada `GET /productos/{id}` devuelve 404 → inserta el producto en la BD o corrige el id en la cotización.
- **Puerto distinto**: Revisa `src/main/resources/application.properties` para confirmar `server.port`.
- **Error package Java (main.java...)**: Mueve archivos a la ruta correcta: `src/main/java/com/...` y que la primera línea `package com....` coincida.
- **"Generated security password" en logs**: Spring Boot dev auto-configuró seguridad. Revisa configuración de Spring Security si tu API requiere autenticación y ajusta las credenciales o desactívala en dev.

---

## Entrega final (comprimir)
Antes de enviar, comprime la carpeta completa con la siguiente estructura (ejemplo):
```
Cotizacion-Proyecto-Final.zip
  Cotizacion-Microservicios/   <-- todo lo que describimos arriba
```
Incluye además: `Informe_Cotizacion.docx`, `Informe_Cotizacion.pdf`, y las imágenes de los diagramas en `informe/diagramas/`.

---

## Contacto / notas
Si quieres, puedo:
- Generar el `README.md` directamente dentro del zip (ya hecho aquí).
- Ajustar los comandos según los puertos exactos que tengas (si me pegas `application.properties` de cada servicio).

¡Listo! Con este `README.md` tu entrega tendrá las instrucciones claras para que el profesor pruebe y ejecute el proyecto. Ajusta los puertos/credenciales según lo que tengas config en cada microservicio.
