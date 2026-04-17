package br.com.itau.mensagens.service.domain;

import br.com.itau.mensagens.model.Status;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class MensagemResponseDomain {
    private Long id;
    private String conteudo;
    private String remetente;
    private LocalDateTime dataEnvio;
    private Status status;
}
