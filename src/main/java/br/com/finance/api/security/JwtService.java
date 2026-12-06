package br.com.finance.api.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.UUID;

@Service
public class JwtService {

    private final SecretKey chave;
    private final long validadeMs;

    public JwtService(
            @Value("${finance.jwt.secret}") String segredo,
            @Value("${finance.jwt.expiration-ms:86400000}") long validadeMs) {

        byte[] chaveBytes = Decoders.BASE64.decode(segredo);
        this.chave = Keys.hmacShaKeyFor(chaveBytes);
        this.validadeMs = validadeMs;
    }

    public String gerarToken(UUID usuarioId, String email) {
        Date agora = new Date();
        Date expiracao = new Date(agora.getTime() + validadeMs);

        return Jwts.builder()
                .subject(usuarioId.toString())
                .claim("email", email)
                .issuedAt(agora)
                .expiration(expiracao)
                .signWith(chave)
                .compact();
    }

    public Claims validarToken(String token) {
        return Jwts.parser()
                .verifyWith(chave)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }
}