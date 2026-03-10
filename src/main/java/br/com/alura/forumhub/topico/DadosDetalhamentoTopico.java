package br.com.alura.forumhub.topico;

import br.com.alura.forumhub.curso.Cursos;
import java.time.LocalDateTime;

public record DadosDetalhamentoTopico(
        Long id,
        String titulo,
        String mensagem,
        String autor,
        Cursos curso,
        Status status,
        LocalDateTime dataCriacao
) {
    public DadosDetalhamentoTopico(Topico topico) {
        this(
                topico.getId(),
                topico.getTitulo(),
                topico.getMensagem(),
                topico.getAutor() != null ? topico.getAutor().getLogin() : null,
                topico.getCurso(),
                topico.getStatus(),
                topico.getDataCriacao()
        );
    }
}
