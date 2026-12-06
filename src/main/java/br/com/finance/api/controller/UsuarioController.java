package br.com.finance.api.controller;

import br.com.finance.api.dto.CadastroUsuarioDTO;
import br.com.finance.api.entity.Usuario;
import br.com.finance.api.service.UsuarioService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @PostMapping
    public ResponseEntity<?> cadastrar(
            @RequestBody CadastroUsuarioDTO dto) {
        try {
            Usuario usuario = usuarioService.cadastrar(dto);

            return ResponseEntity.status(HttpStatus.CREATED).body(
                    Map.of(
                            "id", usuario.getId().toString(),
                            "nome", usuario.getNome(),
                            "email", usuario.getEmail(),
                            "criadoEm", usuario.getCriadoEm().toString(),
                            "mensagem", "Usuário cadastrado com sucesso."));

        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(
                    Map.of("erro", e.getMessage()));
        }
    }
}