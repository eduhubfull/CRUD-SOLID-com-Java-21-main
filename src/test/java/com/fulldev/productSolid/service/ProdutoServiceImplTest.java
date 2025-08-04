package com.fulldev.productSolid.service;

import com.fulldev.productSolid.dto.ProdutoRequestDTO;
import com.fulldev.productSolid.dto.ProdutoResponseDTO;
import com.fulldev.productSolid.entity.ProdutoEntity;
import com.fulldev.productSolid.exception.ResourceNotFoundException;
import com.fulldev.productSolid.factory.ProdutoFactory;
import com.fulldev.productSolid.mapper.ProdutoMapper;
import com.fulldev.productSolid.repository.ProdutoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class ProdutoServiceImplTest {

    private ProdutoRepository repo;
    private ProdutoMapper mapper;
    private ProdutoFactory factory;
    private ProdutoServiceImpl service;

    @BeforeEach
    void setup() {
        repo = mock(ProdutoRepository.class);
        mapper = new ProdutoMapper();
        factory = new ProdutoFactory();
        service = new ProdutoServiceImpl(repo, mapper, factory);
    }

    @Test
    void deveSalvarProduto() {
        var dto = new ProdutoRequestDTO("notebook", 2000.0, 10);
        var entity = factory.criar(dto);
        entity.setId(1L);

        when(repo.save(any())).thenReturn(entity);

        ProdutoResponseDTO response = service.salvar(dto);

        assertEquals("Notebook", response.nome());
        assertEquals(2000.0, response.preco());
        assertEquals(10, response.quantidade());
    }
    @Test
    void deveListarTodosProdutos() {
        var p1 = new ProdutoEntity(); p1.setId(1L); p1.setNome("A"); p1.setPreco(1.0); p1.setQuantidade(1);
        var p2 = new ProdutoEntity(); p2.setId(2L); p2.setNome("B"); p2.setPreco(2.0); p2.setQuantidade(2);

        when(repo.findAll()).thenReturn(List.of(p1, p2));

        var lista = service.listar();

        assertEquals(2, lista.size());
    }

    @Test
    void deveBuscarProdutoPorId() {
        var produto = new ProdutoEntity();
        produto.setId(1L);
        produto.setNome("Celular");
        produto.setPreco(1200.0);
        produto.setQuantidade(5);

        when(repo.findById(1L)).thenReturn(Optional.of(produto));

        var resultado = service.buscarPorId(1L);

        assertEquals("Celular", resultado.nome());
    }
    @Test
    void deveLancarExcecao_ProdutoNaoEncontrado() {
        when(repo.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> service.buscarPorId(1L));
    }
    @Test
    void deveAtualizarProduto() {
        var existente = new ProdutoEntity();
        existente.setId(1L);
        existente.setNome("Velho");
        existente.setPreco(100.0);
        existente.setQuantidade(1);

        var dto = new ProdutoRequestDTO("Novo", 200.0, 5);

        when(repo.findById(1L)).thenReturn(Optional.of(existente));
        when(repo.save(any())).thenReturn(existente);

        var atualizado = service.atualizar(1L, dto);

        assertEquals("Novo", atualizado.nome());
        assertEquals(200.0, atualizado.preco());
    }
    @Test
    void deveDeletarProduto() {
        when(repo.existsById(1L)).thenReturn(true);

        assertDoesNotThrow(() -> service.deletar(1L));
        verify(repo).deleteById(1L);
    }
    @Test
    void deveLancarExcecaoAoDeletarProdutoInexistente() {
        when(repo.existsById(999L)).thenReturn(false);

        assertThrows(ResourceNotFoundException.class, () -> service.deletar(999L));
    }

}
