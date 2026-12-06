package br.com.finance.api.controller;

import br.com.finance.api.dto.PlanejamentoDTO;
import br.com.finance.api.entity.Planejamento;
import br.com.finance.api.service.PlanejamentoService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/planejamentos")
public class PlanejamentoController {

    private final PlanejamentoService planejamentoService;

    public PlanejamentoController(
            PlanejamentoService planejamentoService) {
        this.planejamentoService = planejamentoService;
    }

    @PostMapping
    public ResponseEntity<?> criar(
            @RequestBody PlanejamentoDTO dto,
            Authentication authentication) {

        try {
            UUID usuarioId = (UUID) authentication.getCredentials();

            Planejamento planejamento = planejamentoService.criar(dto, usuarioId);

            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(converterParaResposta(planejamento));

        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("erro", e.getMessage()));
        }
    }

    @GetMapping
    public ResponseEntity<List<Map<String, Object>>> listar(
            Authentication authentication) {

        UUID usuarioId = (UUID) authentication.getCredentials();

        List<Map<String, Object>> resposta = planejamentoService.listar(usuarioId)
                .stream()
                .map(this::converterParaResposta)
                .toList();

        return ResponseEntity.ok(resposta);
    }

    @GetMapping("/mes")
    public ResponseEntity<?> listarPorMes(
            @RequestParam Integer mes,
            @RequestParam Integer ano,
            Authentication authentication) {

        try {
            UUID usuarioId = (UUID) authentication.getCredentials();

            List<Map<String, Object>> resposta = planejamentoService.listarPorMes(usuarioId, mes, ano)
                    .stream()
                    .map(this::converterParaResposta)
                    .toList();

            return ResponseEntity.ok(resposta);

        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("erro", e.getMessage()));
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> atualizar(
            @PathVariable UUID id,
            @RequestBody PlanejamentoDTO dto,
            Authentication authentication) {

        try {
            UUID usuarioId = (UUID) authentication.getCredentials();

            Planejamento planejamento = planejamentoService.atualizar(id, dto, usuarioId);

            return ResponseEntity.ok(
                    converterParaResposta(planejamento));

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

        planejamentoService.excluir(id, usuarioId);

        return ResponseEntity.noContent().build();
    }

    private Map<String, Object> converterParaResposta(
            Planejamento planejamento) {

        return Map.of(
                "id", planejamento.getId(),
                "categoria", planejamento.getCategoria(),
                "limiteMensal", planejamento.getLimiteMensal(),
                "mes", planejamento.getMes(),
                "ano", planejamento.getAno());
    }
}