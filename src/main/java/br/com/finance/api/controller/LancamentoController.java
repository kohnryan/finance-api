package br.com.finance.api.controller;

import br.com.finance.api.dto.LancamentoDTO;
import br.com.finance.api.entity.Lancamento;
import br.com.finance.api.service.LancamentoService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/lancamentos")
public class LancamentoController {

    private final LancamentoService lancamentoService;

    public LancamentoController(LancamentoService lancamentoService) {
        this.lancamentoService = lancamentoService;
    }

    @PostMapping
    public ResponseEntity<?> criar(
            @RequestBody LancamentoDTO dto,
            Authentication authentication) {

        try {
            UUID usuarioId = (UUID) authentication.getCredentials();

            Lancamento lancamento = lancamentoService.criar(dto, usuarioId);

            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(converterParaResposta(lancamento));

        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("erro", e.getMessage()));
        }
    }

    @GetMapping
    public ResponseEntity<List<Lancamento>> listar(
            Authentication authentication) {

        UUID usuarioId = (UUID) authentication.getCredentials();

        return ResponseEntity.ok(
                lancamentoService.listar(usuarioId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> atualizar(
            @PathVariable UUID id,
            @RequestBody LancamentoDTO dto,
            Authentication authentication) {

        try {
            UUID usuarioId = (UUID) authentication.getCredentials();

            Lancamento lancamento = lancamentoService.atualizar(id, dto, usuarioId);

            return ResponseEntity.ok(
                    converterParaResposta(lancamento));

        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("erro", e.getMessage()));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> excluir(
            @PathVariable UUID id,
            Authentication authentication) {

        UUID usuarioId = (UUID) authentication.getCredentials();

        lancamentoService.excluir(id, usuarioId);

        return ResponseEntity.noContent().build();
    }

    private Map<String, Object> converterParaResposta(
            Lancamento lancamento) {

        return Map.of(
                "id", lancamento.getId(),
                "descricao", lancamento.getDescricao(),
                "valor", lancamento.getValor(),
                "tipo", lancamento.getTipo(),
                "categoria", lancamento.getCategoria(),
                "data", lancamento.getData());
    }
}