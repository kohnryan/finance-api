package br.com.finance.api.dto;

import java.math.BigDecimal;

public record PlanejamentoDTO(
        String categoria,
        BigDecimal limiteMensal,
        Integer mes,
        Integer ano
) {
}