package br.com.finance.api.controller;

import br.com.finance.api.dto.LoginUsuarioDTO;
import br.com.finance.api.entity.Usuario;
import br.com.finance.api.security.JwtService;
import br.com.finance.api.service.AuthService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;
    private final JwtService jwtService;

    public AuthController(
            AuthService authService,
            JwtService jwtService) {
        this.authService = authService;
        this.jwtService = jwtService;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginUsuarioDTO dto) {
        try {
            Usuario usuario = authService.autenticar(dto);

            String token = jwtService.gerarToken(
                    usuario.getId(),
                    usuario.getEmail());

            return ResponseEntity.ok(Map.of(
                    "token", token,
                    "tipo", "Bearer",
                    "usuario", Map.of(
                            "id", usuario.getId().toString(),
                            "nome", usuario.getNome(),
                            "email", usuario.getEmail())));

        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("erro", e.getMessage()));
        }
    }

    @GetMapping("/me")
    public ResponseEntity<?> usuarioAutenticado(
            Authentication authentication) {

        if (authentication == null || !authentication.isAuthenticated()) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("erro", "Usuário não autenticado."));
        }

        UUID usuarioId = (UUID) authentication.getCredentials();

        return ResponseEntity.ok(Map.of(
                "id", usuarioId.toString(),
                "email", authentication.getName(),
                "mensagem", "Token JWT válido."));
    }
}