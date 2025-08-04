package com.fulldev.productSolid.factory;

import com.fulldev.productSolid.dto.ProdutoRequestDTO;
import com.fulldev.productSolid.entity.ProdutoEntity;
import org.springframework.stereotype.Component;

@Component
public class ProdutoFactory {

    public ProdutoEntity criar(ProdutoRequestDTO dto) {

        var p = new ProdutoEntity();
        p.setNome(dto.nome());
        p.setPreco(dto.preco());
        p.setQuantidade(dto.quantidade());

        return p;
    }
}
