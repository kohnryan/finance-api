package br.com.finance.api.dto;

public record CadastroUsuarioDTO(
        String nome,
        String email,
        String senha
) {
}