package com.cotizacionsa.auth_service.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.security.Key;
import java.util.Date;

@Service
public class JwtService {

    // ⚠️ Reemplaza esta clave por una más segura y ponla en application.properties
    private static final String SECRET = "cambiar-esta-clave-por-una-muy-larga-y-segura-1234567890123456";
    private final Key key = Keys.hmacShaKeyFor(SECRET.getBytes());
    private final long EXP_MS = 1000L * 60 * 60 * 6; // 6 horas

    /**
     * Genera un JWT con username como subject.
     */
    public String generarToken(String username) {
        Date now = new Date();
        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(now)
                .setExpiration(new Date(now.getTime() + EXP_MS))
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }

    /**
     * Extrae el username (subject) de un JWT.
     */
    public String extraerUsername(String token) {
        return getClaims(token).getSubject();
    }

    /**
     * Valida si el token corresponde al usuario y no está expirado.
     */
    public boolean validarToken(String token, UserDetails userDetails) {
        try {
            final String username = extraerUsername(token);
            return (username != null
                    && username.equals(userDetails.getUsername())
                    && !isTokenExpired(token));
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Verifica si el token está expirado.
     */
    private boolean isTokenExpired(String token) {
        return getClaims(token).getExpiration().before(new Date());
    }

    /**
     * Obtiene los claims del token de forma segura.
     */
    private Claims getClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }
}
