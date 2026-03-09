CREATE TABLE topicos (
     id BIGINT NOT NULL AUTO_INCREMENT,
     titulo VARCHAR(100) NOT NULL,
     mensagem VARCHAR(1000) NOT NULL,
     data_criacao DATETIME NOT NULL,
     status VARCHAR(50) NOT NULL,
     curso VARCHAR(50) NOT NULL,
     autor_id BIGINT,
     PRIMARY KEY (id),
     CONSTRAINT fk_topico_autor FOREIGN KEY (autor_id) REFERENCES usuarios(id)
);