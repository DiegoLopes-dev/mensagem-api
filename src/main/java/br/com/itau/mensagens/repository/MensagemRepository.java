package br.com.itau.mensagens.repository;

import br.com.itau.mensagens.repository.entity.MensagemEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MensagemRepository extends JpaRepository<MensagemEntity, Long> {
}
