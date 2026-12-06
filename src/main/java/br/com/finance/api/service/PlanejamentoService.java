package br.com.finance.api.service;

import br.com.finance.api.dto.PlanejamentoDTO;
import br.com.finance.api.entity.Planejamento;
import br.com.finance.api.entity.Usuario;
import br.com.finance.api.repository.PlanejamentoRepository;
import br.com.finance.api.repository.UsuarioRepository;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Service
public class PlanejamentoService {

    private final PlanejamentoRepository planejamentoRepository;
    private final UsuarioRepository usuarioRepository;

    public PlanejamentoService(
            PlanejamentoRepository planejamentoRepository,
            UsuarioRepository usuarioRepository) {
        this.planejamentoRepository = planejamentoRepository;
        this.usuarioRepository = usuarioRepository;
    }

    @Transactional
    public Planejamento criar(PlanejamentoDTO dto, UUID usuarioId) {

        validar(dto);

        String categoria = dto.categoria().trim();

        if (planejamentoRepository.existsByUsuario_IdAndCategoriaAndMesAndAno(
                usuarioId, categoria, dto.mes(), dto.ano())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Já existe um planejamento para esta categoria neste mês.");
        }

        Usuario usuario = usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Usuário não encontrado."));

        Planejamento planejamento = new Planejamento();

        preencherPlanejamento(planejamento, dto);
        planejamento.setUsuario(usuario);

        return planejamentoRepository.save(planejamento);
    }

    @Transactional(readOnly = true)
    public List<Planejamento> listar(UUID usuarioId) {
        return planejamentoRepository
                .findAllByUsuario_IdOrderByAnoDescMesDesc(usuarioId);
    }

    @Transactional(readOnly = true)
    public List<Planejamento> listarPorMes(
            UUID usuarioId,
            Integer mes,
            Integer ano) {

        if (mes == null || mes < 1 || mes > 12) {
            throw new IllegalArgumentException("Mês inválido.");
        }

        if (ano == null || ano < 2000 || ano > 2100) {
            throw new IllegalArgumentException("Ano inválido.");
        }

        return planejamentoRepository
                .findAllByUsuario_IdAndMesAndAno(usuarioId, mes, ano);
    }

    @Transactional
    public Planejamento atualizar(
            UUID planejamentoId,
            PlanejamentoDTO dto,
            UUID usuarioId) {

        validar(dto);

        Planejamento planejamento = buscarDoUsuario(
                planejamentoId, usuarioId);

        String categoria = dto.categoria().trim();

        boolean duplicado = planejamentoRepository
                .existsByUsuario_IdAndCategoriaAndMesAndAno(
                        usuarioId, categoria, dto.mes(), dto.ano());

        boolean mesmaReferencia = planejamento.getCategoria()
                .equalsIgnoreCase(categoria)
                && planejamento.getMes().equals(dto.mes())
                && planejamento.getAno().equals(dto.ano());

        if (duplicado && !mesmaReferencia) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Já existe um planejamento para esta categoria neste mês.");
        }

        preencherPlanejamento(planejamento, dto);

        return planejamentoRepository.save(planejamento);
    }

    @Transactional
    public void excluir(UUID planejamentoId, UUID usuarioId) {

        Planejamento planejamento = buscarDoUsuario(
                planejamentoId, usuarioId);

        planejamentoRepository.delete(planejamento);
    }

    private Planejamento buscarDoUsuario(
            UUID planejamentoId,
            UUID usuarioId) {

        return planejamentoRepository
                .findByIdAndUsuario_Id(planejamentoId, usuarioId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Planejamento não encontrado."));
    }

    private void preencherPlanejamento(
            Planejamento planejamento,
            PlanejamentoDTO dto) {

        planejamento.setCategoria(dto.categoria().trim());
        planejamento.setLimiteMensal(dto.limiteMensal());
        planejamento.setMes(dto.mes());
        planejamento.setAno(dto.ano());
    }

    private void validar(PlanejamentoDTO dto) {

        if (dto == null) {
            throw new IllegalArgumentException(
                    "Os dados do planejamento são obrigatórios.");
        }

        if (dto.categoria() == null || dto.categoria().isBlank()) {
            throw new IllegalArgumentException(
                    "A categoria é obrigatória.");
        }

        if (dto.categoria().trim().length() > 50) {
            throw new IllegalArgumentException(
                    "A categoria deve ter no máximo 50 caracteres.");
        }

        if (dto.limiteMensal() == null
                || dto.limiteMensal().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(
                    "O limite mensal deve ser maior que zero.");
        }

        if (dto.mes() == null || dto.mes() < 1 || dto.mes() > 12) {
            throw new IllegalArgumentException("Mês inválido.");
        }

        if (dto.ano() == null || dto.ano() < 2000 || dto.ano() > 2100) {
            throw new IllegalArgumentException("Ano inválido.");
        }
    }
}