package com.fulldev.productSolid.mapper;

import com.fulldev.productSolid.dto.ProdutoRequestDTO;
import com.fulldev.productSolid.dto.ProdutoResponseDTO;
import com.fulldev.productSolid.entity.ProdutoEntity;
import org.springframework.stereotype.Component;

@Component
public class ProdutoMapper {

    public ProdutoEntity entity(ProdutoRequestDTO dto) {

        var ent = new ProdutoEntity();
        ent.setNome(dto.nome());
        ent.setPreco(dto.preco());
        ent.setQuantidade(dto.quantidade());

        return ent;
    }

    public ProdutoResponseDTO toDTO(ProdutoEntity ent) {
        return new ProdutoResponseDTO(ent.getId(), ent.getNome(), ent.getPreco(), ent.getQuantidade());
    }
}
