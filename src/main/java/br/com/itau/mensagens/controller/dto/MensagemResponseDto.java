package br.com.itau.mensagens.controller.dto;

import br.com.itau.mensagens.model.Status;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MensagemResponseDto {

    private Long id;
    private String conteudo;
    private String remetente;
    private LocalDateTime dataEnvio;
    private Status status;
}
