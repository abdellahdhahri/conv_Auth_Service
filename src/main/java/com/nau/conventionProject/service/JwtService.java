package com.nau.conventionProject.service;

import java.util.Date;
import java.util.function.Function;

import org.springframework.stereotype.Service;

import com.nau.conventionProject.models.User;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

@Service
public class JwtService {
    private final String SECRET_KEY = "Rp/sugsoLL2L2NCCDj0/G8HoqXGV2M/KFnR/2IgXPkA=";

    // Générer un token JWT
    public String generateToken(User user) {
        return Jwts.builder()
                .claim("role", user.getRole().name()) // rôle dans le token
                .setSubject(user.getName())           // username
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 10)) // 10h
                .signWith(SignatureAlgorithm.HS256, SECRET_KEY)
                .compact();
    }

    // Extraire toutes les claims du token
    public Claims extractAllClaims(String token) {
        return Jwts.parser()
                .setSigningKey(SECRET_KEY)
                .parseClaimsJws(token)
                .getBody();
    }

    // Méthode générique pour extraire une claim spécifique
    public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
        final Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims);
    }

    // Extraire le nom d'utilisateur
    public String extractUserName(String token) {
        return extractClaim(token, Claims::getSubject);
    }

    // Extraire le rôle
    public String extractRole(String token) {
        return extractAllClaims(token).get("role", String.class);
    }

    // Extraire la date d’expiration
    public Date extractExpiration(String token) {
        return extractClaim(token, Claims::getExpiration);
    }

    // Vérifier si le token est expiré
    private boolean isTokenExpired(String token) {
        return extractExpiration(token).before(new Date());
    }

    // Vérifier si le token est valide
    public boolean isTokenValid(String token) {
        try {
            String username = extractUserName(token);
            return (username != null && !isTokenExpired(token));
        } catch (Exception e) {
            return false;
        }
    }
}
