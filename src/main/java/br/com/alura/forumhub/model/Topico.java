package br.com.alura.forumhub.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;


@Entity
@Table(name = "topicos")
public class Topico {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String titulo;
    private String mensagem;
    private LocalDateTime dataCriacao;
    private String status;
    private String autor;
    private String curso;

    public Topico(){}

    public Topico(String titulo, String mensagem, String autor, String curso){
        this.titulo = titulo;
        this.mensagem = mensagem;
        this.autor = autor;
        this.curso = curso;
        this.status = "ABERTO";
        this.dataCriacao = LocalDateTime.now();
    }
}
