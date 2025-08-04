package com.fulldev.productSolid.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fulldev.productSolid.dto.ProdutoRequestDTO;
import com.fulldev.productSolid.dto.ProdutoResponseDTO;
import com.fulldev.productSolid.service.ProdutoService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
//import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import static org.springframework.mock.http.server.reactive.MockServerHttpRequest.put;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ProdutoController.class)
public class ProdutoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    //@MockBean
    private ProdutoService produtoService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void deveCriarProduto() throws Exception {
        ProdutoRequestDTO request = new ProdutoRequestDTO("Mouse", 99.99, 20);
        ProdutoResponseDTO response = new ProdutoResponseDTO(1L, "Mouse", 99.99, 20);

        when(produtoService.salvar(any())).thenReturn(response);

        mockMvc.perform(post("/api/produtos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.nome").value("Mouse"));
    }
    @Test
    void deveListarProdutos() throws Exception {
        var p1 = new ProdutoResponseDTO(1L, "Teclado", 150.0, 10);
        var p2 = new ProdutoResponseDTO(2L, "Monitor", 999.99, 5);

        when(produtoService.listar()).thenReturn(List.of(p1, p2));

        mockMvc.perform(get("/api/produtos"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].nome").value("Teclado"))
                .andExpect(jsonPath("$[1].nome").value("Monitor"));
    }
    @Test
    void deveBuscarPorId() throws Exception {
        var produto = new ProdutoResponseDTO(1L, "Fone", 49.90, 15);

        when(produtoService.buscarPorId(1L)).thenReturn(produto);

        mockMvc.perform(get("/api/produtos/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nome").value("Fone"));
    }
    @Test
    void deveAtualizarProduto() throws Exception {
        var request = new ProdutoRequestDTO("Mouse Gamer", 120.0, 25);
        var response = new ProdutoResponseDTO(1L, "Mouse Gamer", 120.0, 25);

        when(produtoService.atualizar(eq(1L), any())).thenReturn(response);

        mockMvc.perform(put("/api/produtos/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nome").value("Mouse Gamer"))
    }
    @Test
    void deveDeletarProduto() throws Exception {
        doNothing().when(produtoService).deletar(1L);

        mockMvc.perform(delete("/api/produtos/1"))
                .andExpect(status().isNoContent());
    }

}
