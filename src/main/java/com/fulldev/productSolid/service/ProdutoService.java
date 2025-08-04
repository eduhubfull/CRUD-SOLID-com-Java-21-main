package com.fulldev.productSolid.service;

import com.fulldev.productSolid.dto.ProdutoRequestDTO;
import com.fulldev.productSolid.dto.ProdutoResponseDTO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface ProdutoService {

    ProdutoResponseDTO salvar(ProdutoRequestDTO dto);
    List<ProdutoResponseDTO> listar();
    ProdutoResponseDTO buscarPorId(Long id);
    ProdutoResponseDTO atualizar(Long id, ProdutoRequestDTO dto);

    void deletar(Long id);

}
