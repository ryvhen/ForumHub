package br.com.alura.forumhub.topico;

import br.com.alura.forumhub.curso.Cursos;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record DadosCadastroTopico(@NotBlank String titulo,
                                  @NotBlank String mensagem,
                                  @NotNull Cursos curso) {
}
