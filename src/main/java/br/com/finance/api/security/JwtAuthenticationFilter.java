package br.com.finance.api.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;
import java.util.UUID;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtService jwtService;

    public JwtAuthenticationFilter(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain)
            throws ServletException, IOException {

        String authorization = request.getHeader("Authorization");

        System.out.println("Requisição: " + request.getMethod()
                + " " + request.getRequestURI());

        if (authorization == null
                || !authorization.startsWith("Bearer ")) {

            System.out.println("Nenhum Bearer Token recebido.");

            filterChain.doFilter(request, response);
            return;
        }

        String token = authorization.substring(7).trim();

        try {
            Claims claims = jwtService.validarToken(token);

            UUID usuarioId = UUID.fromString(claims.getSubject());
            String email = claims.get("email", String.class);

            UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(
                    email,
                    usuarioId,
                    List.of(
                            new SimpleGrantedAuthority("ROLE_USER")));

            SecurityContextHolder.getContext()
                    .setAuthentication(authentication);

            System.out.println("JWT válido para: " + email);
            System.out.println("UUID autenticado: " + usuarioId);

        } catch (JwtException | IllegalArgumentException e) {

            SecurityContextHolder.clearContext();

            System.out.println("Falha ao validar JWT: "
                    + e.getMessage());

            response.setStatus(
                    HttpServletResponse.SC_UNAUTHORIZED);

            response.setContentType("application/json");
            response.setCharacterEncoding("UTF-8");

            response.getWriter().write(
                    "{\"erro\":\"Token JWT inválido ou expirado.\"}");

            return;
        }

        System.out.println("Authentication: "
                + SecurityContextHolder.getContext()
                        .getAuthentication());

        filterChain.doFilter(request, response);
    }
}