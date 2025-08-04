package com.fulldev.productSolid;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fulldev.productSolid.dto.ProdutoRequestDTO;
import com.fulldev.productSolid.entity.ProdutoEntity;
import com.fulldev.productSolid.repository.ProdutoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.reactive.server.WebTestClient;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ActiveProfiles("test")
public class ProdutoIntegrationTest {

    @LocalServerPort
    private int port;

    private ProdutoRepository produtoRepository;
    private ObjectMapper objectMapper;

    public ProdutoIntegrationTest(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }
    public ProdutoIntegrationTest(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }
    private WebTestClient webTestClient;

    @BeforeEach
    void setup() {
        produtoRepository.deleteAll();
        webTestClient = WebTestClient.bindToServer().baseUrl("http://localhost:" + port).build();
    }
    @Test
    void deveSalvarEBuscarProduto() {
        ProdutoRequestDTO request = new ProdutoRequestDTO("TV", 1800.0, 3);

        webTestClient.post()
                .uri("/api/produtos")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(request)
                .exchange()
                .expectStatus().isCreated()
                .expectBody()
                .jsonPath("$.id").isNotEmpty()
                .jsonPath("$.nome").isEqualTo("TV");

        ProdutoEntity saved = produtoRepository.findAll().get(0);

        webTestClient.get()
                .uri("/api/produtos/" + saved.getId())
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$.nome").isEqualTo("TV")
                .jsonPath("$.preco").isEqualTo(1800.0)
                .jsonPath("$.quantidade").isEqualTo(3);
    }
    @Test
    void deveListarProdutos() {
        ProdutoEntity p1 = new ProdutoEntity();
        p1.setNome("Caneta"); p1.setPreco(2.5); p1.setQuantidade(100);
        ProdutoEntity p2 = new ProdutoEntity();
        p2.setNome("Caderno"); p2.setPreco(15.0); p2.setQuantidade(50);
        produtoRepository.save(p1);
        produtoRepository.save(p2);

        webTestClient.get()
                .uri("/api/produtos")
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$[0].nome").isEqualTo("Caneta")
                .jsonPath("$[1].nome").isEqualTo("Caderno");
    }
    @Test
    void deveAtualizarProduto() {
        ProdutoEntity p = new ProdutoEntity();
        p.setNome("Mesa"); p.setPreco(300.0); p.setQuantidade(2);
        produtoRepository.save(p);

        ProdutoRequestDTO update = new ProdutoRequestDTO("Mesa Gamer", 550.0, 1);

        webTestClient.put()
                .uri("/api/produtos/" + p.getId())
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(update)
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$.nome").isEqualTo("Mesa Gamer")
                .jsonPath("$.preco").isEqualTo(550.0);
    }
    @Test
    void deveDeletarProduto() {
        ProdutoEntity p = new ProdutoEntity();
        p.setNome("Cadeira"); p.setPreco(199.9); p.setQuantidade(5);
        produtoRepository.save(p);

        webTestClient.delete()
                .uri("/api/produtos/" + p.getId())
                .exchange()
                .expectStatus().isNoContent();

        assert produtoRepository.findById(p.getId()).isEmpty();
    }

}
