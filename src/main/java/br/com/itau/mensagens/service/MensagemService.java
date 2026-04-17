package br.com.itau.mensagens.service;

import br.com.itau.mensagens.controller.dto.MensagemRequestDto;
import br.com.itau.mensagens.exception.MensagemNaoEncontradaException;
import br.com.itau.mensagens.model.Status;
import br.com.itau.mensagens.repository.MensagemRepository;
import br.com.itau.mensagens.repository.entity.MensagemEntity;
import br.com.itau.mensagens.service.domain.MensagemResponseDomain;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class MensagemService {

    private final MensagemRepository mensagemRepository;

    public MensagemResponseDomain buscar(Long id) {
        return mensagemRepository.findById(id)
                .map(this::toDomain)
                .orElseThrow(() -> new MensagemNaoEncontradaException(
                        "Nenhuma mensagem com o id " + id + " foi encontrada em nossa base de dados"));
    }

    public MensagemResponseDomain salvar(MensagemRequestDto requestDto) {
        MensagemEntity entity = new MensagemEntity();
        entity.setConteudo(requestDto.getConteudo());
        entity.setRemetente(requestDto.getRemetente());
        entity.setDataEnvio(LocalDateTime.now());
        entity.setStatus(Status.ENVIADO);

        MensagemEntity savedEntity = mensagemRepository.save(entity);
        return toDomain(savedEntity);
    }

    private MensagemResponseDomain toDomain(MensagemEntity entity) {
        if (entity == null) {
            return null;
        }
        MensagemResponseDomain domain = new MensagemResponseDomain();
        domain.setId(entity.getId());
        domain.setConteudo(entity.getConteudo());
        domain.setRemetente(entity.getRemetente());
        domain.setDataEnvio(entity.getDataEnvio());
        domain.setStatus(entity.getStatus());
        return domain;
    }
}
