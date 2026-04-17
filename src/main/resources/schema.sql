CREATE TABLE mensagem (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    conteudo VARCHAR(255) NOT NULL,
    remetente VARCHAR(100) NOT NULL,
    data_envio TIMESTAMP,
    status VARCHAR(10)
);
