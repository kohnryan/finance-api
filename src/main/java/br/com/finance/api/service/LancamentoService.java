package br.com.finance.api.service;

import br.com.finance.api.dto.LancamentoDTO;
import br.com.finance.api.entity.Lancamento;
import br.com.finance.api.entity.Usuario;
import br.com.finance.api.repository.LancamentoRepository;
import br.com.finance.api.repository.UsuarioRepository;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Service
public class LancamentoService {

    private final LancamentoRepository lancamentoRepository;
    private final UsuarioRepository usuarioRepository;

    public LancamentoService(
            LancamentoRepository lancamentoRepository,
            UsuarioRepository usuarioRepository) {
        this.lancamentoRepository = lancamentoRepository;
        this.usuarioRepository = usuarioRepository;
    }

    @Transactional
    public Lancamento criar(LancamentoDTO dto, UUID usuarioId) {

        validar(dto);

        Usuario usuario = usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Usuário não encontrado."));

        Lancamento lancamento = new Lancamento();

        preencherLancamento(lancamento, dto);
        lancamento.setUsuario(usuario);

        return lancamentoRepository.save(lancamento);
    }

    @Transactional(readOnly = true)
    public List<Lancamento> listar(UUID usuarioId) {
        return lancamentoRepository
                .findAllByUsuario_IdOrderByDataDesc(usuarioId);
    }

    @Transactional
    public Lancamento atualizar(
            UUID lancamentoId,
            LancamentoDTO dto,
            UUID usuarioId) {

        validar(dto);

        Lancamento lancamento = buscarLancamentoDoUsuario(
                lancamentoId, usuarioId);

        preencherLancamento(lancamento, dto);

        return lancamentoRepository.save(lancamento);
    }

    @Transactional
    public void excluir(UUID lancamentoId, UUID usuarioId) {

        Lancamento lancamento = buscarLancamentoDoUsuario(
                lancamentoId, usuarioId);

        lancamentoRepository.delete(lancamento);
    }

    private Lancamento buscarLancamentoDoUsuario(
            UUID lancamentoId,
            UUID usuarioId) {

        return lancamentoRepository
                .findByIdAndUsuario_Id(lancamentoId, usuarioId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Lançamento não encontrado."));
    }

    private void preencherLancamento(
            Lancamento lancamento,
            LancamentoDTO dto) {

        lancamento.setDescricao(dto.descricao().trim());
        lancamento.setValor(dto.valor());
        lancamento.setTipo(dto.tipo().toUpperCase());
        lancamento.setCategoria(dto.categoria().trim());
        lancamento.setData(dto.data());
    }

    private void validar(LancamentoDTO dto) {

        if (dto == null) {
            throw new IllegalArgumentException(
                    "Os dados do lançamento são obrigatórios.");
        }

        if (dto.descricao() == null || dto.descricao().isBlank()) {
            throw new IllegalArgumentException(
                    "A descrição é obrigatória.");
        }

        if (dto.valor() == null ||
                dto.valor().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(
                    "O valor deve ser maior que zero.");
        }

        if (dto.tipo() == null ||
                !(dto.tipo().equalsIgnoreCase("RECEITA")
                || dto.tipo().equalsIgnoreCase("DESPESA"))) {
            throw new IllegalArgumentException(
                    "O tipo deve ser RECEITA ou DESPESA.");
        }

        if (dto.categoria() == null || dto.categoria().isBlank()) {
            throw new IllegalArgumentException(
                    "A categoria é obrigatória.");
        }

        if (dto.data() == null) {
            throw new IllegalArgumentException(
                    "A data é obrigatória.");
        }
    }
}