package br.com.finance.api.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record LancamentoDTO(
        String descricao,
        BigDecimal valor,
        String tipo,
        String categoria,
        LocalDate data
) {
}
