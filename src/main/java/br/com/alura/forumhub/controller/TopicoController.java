    package br.com.alura.forumhub.controller;

    import br.com.alura.forumhub.topico.DadosCadastroTopico;
    import br.com.alura.forumhub.topico.DadosDetalhamentoTopico;
    import br.com.alura.forumhub.topico.Topico;
    import br.com.alura.forumhub.repository.TopicoRepository;
    import jakarta.transaction.Transactional;
    import jakarta.validation.Valid;
    import org.springframework.beans.factory.annotation.Autowired;
    import org.springframework.http.ResponseEntity;
    import org.springframework.web.bind.annotation.PostMapping;
    import org.springframework.web.bind.annotation.RequestBody;
    import org.springframework.web.bind.annotation.RequestMapping;
    import org.springframework.web.bind.annotation.RestController;
    import org.springframework.web.util.UriComponentsBuilder;

    @RestController
    @RequestMapping("topicos")
    public class TopicoController {

        @Autowired
        private TopicoRepository repository;

        @PostMapping
        @Transactional
        public ResponseEntity<DadosDetalhamentoTopico> cadastrar(
                @RequestBody @Valid DadosCadastroTopico dados,
                UriComponentsBuilder uriBuilder) {

            var topico = repository.save(new Topico(dados));

            var uri = uriBuilder.path("/topicos/{id}")
                    .buildAndExpand(topico.getId()).toUri();

            return ResponseEntity.created(uri).body(new DadosDetalhamentoTopico(topico));
        }
    }
