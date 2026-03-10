package br.com.alura.forumhub.topico;

import br.com.alura.forumhub.curso.Cursos;

public record DadosAtualizacaoTopico(
        String titulo,
        String mensagem,
        Cursos curso,
        Status status
) {}
