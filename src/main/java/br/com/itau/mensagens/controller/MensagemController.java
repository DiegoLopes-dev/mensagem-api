package br.com.itau.mensagens.controller;

import br.com.itau.mensagens.controller.dto.MensagemRequestDto;
import br.com.itau.mensagens.controller.dto.MensagemResponseDto;
import br.com.itau.mensagens.service.domain.MensagemResponseDomain;
import br.com.itau.mensagens.service.MensagemService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("messages")
@RequiredArgsConstructor
public class MensagemController {

    private final MensagemService mensagemService;

    @PostMapping
    public ResponseEntity<MensagemResponseDto> criar(@RequestBody @Valid final MensagemRequestDto requestDto) {
        final MensagemResponseDomain responseDomain = mensagemService.salvar(requestDto);
        final MensagemResponseDto responseDto = toDto(responseDomain);

        final URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(responseDto.getId())
                .toUri();

        return ResponseEntity.created(location).body(responseDto);
    }

    @GetMapping("/{id}")
    public ResponseEntity<MensagemResponseDto> buscar(@PathVariable final Long id) {
        final MensagemResponseDomain responseDomain = mensagemService.buscar(id);
        final MensagemResponseDto responseDto = toDto(responseDomain);
        return new ResponseEntity<>(responseDto, HttpStatus.OK);
    }

    private MensagemResponseDto toDto(MensagemResponseDomain domain) {
        if (domain == null) {
            return null;
        }
        return new MensagemResponseDto(
                domain.getId(),
                domain.getConteudo(),
                domain.getRemetente(),
                domain.getDataEnvio(),
                domain.getStatus()
        );
    }
}
