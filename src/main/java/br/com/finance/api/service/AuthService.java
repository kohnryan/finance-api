package br.com.finance.api.service;

import br.com.finance.api.dto.LoginUsuarioDTO;
import br.com.finance.api.entity.Usuario;
import br.com.finance.api.repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(
            UsuarioRepository usuarioRepository,
            PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public Usuario autenticar(LoginUsuarioDTO dto) {
        if (dto.email() == null || dto.email().isBlank()
                || dto.senha() == null || dto.senha().isBlank()) {
            throw new IllegalArgumentException(
                    "E-mail e senha são obrigatórios.");
        }

        String email = dto.email().trim().toLowerCase();

        Usuario usuario = usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException(
                        "E-mail ou senha inválidos."));

        if (!passwordEncoder.matches(dto.senha(), usuario.getSenhaHash())) {
            throw new IllegalArgumentException(
                    "E-mail ou senha inválidos.");
        }

        return usuario;
    }
}