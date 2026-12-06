package br.com.finance.api.repository;

import br.com.finance.api.entity.Lancamento;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface LancamentoRepository
                extends JpaRepository<Lancamento, UUID> {

        List<Lancamento> findAllByUsuario_IdOrderByDataDesc(UUID usuarioId);

        Optional<Lancamento> findByIdAndUsuario_Id(
                        UUID id, UUID usuarioId);
}