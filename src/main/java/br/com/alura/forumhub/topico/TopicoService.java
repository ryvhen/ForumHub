package br.com.alura.forumhub.topico;

import br.com.alura.forumhub.ValidacaoException;
import br.com.alura.forumhub.usuario.Usuario;
import br.com.alura.forumhub.usuario.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
public class TopicoService {

    @Autowired
    private TopicoRepository topicoRepository;

    public Topico cadastrar(DadosCadastroTopico dados) {
        if (topicoRepository.existsByTituloAndMensagem(dados.titulo(), dados.mensagem())) {
            throw new ValidacaoException("Já existe um tópico com esse título e mensagem.");
        }

        Usuario autor = (Usuario) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        var topico = new Topico(dados, autor);
        return topicoRepository.save(topico);
    }

    public Page<DadosListagemTopico> listar(Pageable pageable) {
        return topicoRepository.findAll(pageable).map(DadosListagemTopico::new);
    }

    public DadosDetalhamentoTopico detalhar(Long id) {
        var topico = topicoRepository.findById(id)
                .orElseThrow(() -> new ValidacaoException("Tópico não encontrado com id: " + id));
        return new DadosDetalhamentoTopico(topico);
    }

    public DadosDetalhamentoTopico atualizar(Long id, DadosAtualizacaoTopico dados) {
        var topico = topicoRepository.findById(id)
                .orElseThrow(() -> new ValidacaoException("Tópico não encontrado com id: " + id));

        Usuario usuarioLogado = (Usuario) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if (!topico.getAutor().getId().equals(usuarioLogado.getId())) {
            throw new ValidacaoException("Você não tem permissão para editar este tópico.");
        }

        topico.atualizar(dados);
        return new DadosDetalhamentoTopico(topico);
    }

    public void deletar(Long id) {
        if (!topicoRepository.existsById(id)) {
            throw new ValidacaoException("Tópico não encontrado com id: " + id);
        }
        topicoRepository.deleteById(id);
    }
}
