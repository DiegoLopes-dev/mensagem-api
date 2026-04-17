package br.com.itau.mensagens.controller.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MensagemRequestParamsDto {

    @NotNull(message = "Campo 'id' obrigatório")
    private Long id;
}
