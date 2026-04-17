package br.com.itau.mensagens.controller.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class MensagemRequestDto {

    @NotBlank(message = "O campo 'conteudo' é obrigatório.")
    private String conteudo;

    @NotBlank(message = "O campo 'remetente' é obrigatório.")
    private String remetente;
}
