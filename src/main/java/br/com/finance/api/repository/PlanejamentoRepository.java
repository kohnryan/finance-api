package br.com.finance.api.repository;

import br.com.finance.api.entity.Planejamento;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface PlanejamentoRepository
        extends JpaRepository<Planejamento, UUID> {

    List<Planejamento> findAllByUsuario_IdOrderByAnoDescMesDesc(
            UUID usuarioId);

    List<Planejamento> findAllByUsuario_IdAndMesAndAno(
            UUID usuarioId,
            Integer mes,
            Integer ano);

    Optional<Planejamento> findByIdAndUsuario_Id(
            UUID id,
            UUID usuarioId);

    boolean existsByUsuario_IdAndCategoriaAndMesAndAno(
            UUID usuarioId,
            String categoria,
            Integer mes,
            Integer ano);
}