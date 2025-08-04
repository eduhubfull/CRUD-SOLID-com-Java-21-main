package com.fulldev.productSolid.service;

import com.fulldev.productSolid.dto.ProdutoRequestDTO;
import com.fulldev.productSolid.dto.ProdutoResponseDTO;
import com.fulldev.productSolid.entity.ProdutoEntity;
import com.fulldev.productSolid.exception.ResourceNotFoundException;
import com.fulldev.productSolid.factory.ProdutoFactory;
import com.fulldev.productSolid.mapper.ProdutoMapper;
import com.fulldev.productSolid.repository.ProdutoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProdutoServiceImpl implements ProdutoService{

    private final ProdutoRepository repo;
    private final ProdutoMapper mapper;
    private final ProdutoFactory factory;


    public ProdutoServiceImpl(ProdutoRepository repo, ProdutoMapper mapper, ProdutoFactory factory) {
        this.repo = repo;
        this.mapper = mapper;
        this.factory = factory;
    }

    @Override
    public ProdutoResponseDTO salvar(ProdutoRequestDTO dto) {
        ProdutoEntity entity = factory.criar(dto);

        return mapper.toDTO(repo.save(entity));
    }

    @Override
    public List<ProdutoResponseDTO> listar() {
        return repo.findAll().stream().map(mapper::toDTO).toList();
    }

    @Override
    public ProdutoResponseDTO buscarPorId(Long id) {
        ProdutoEntity e = repo.findById(id).orElseThrow(() ->
                new ResourceNotFoundException("produto não encontrado"));
        return mapper.toDTO(e);
    }

    @Override
    public ProdutoResponseDTO atualizar(Long id, ProdutoRequestDTO dto) {
        ProdutoEntity e = repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Produto não encontrado"));

        e.setNome(dto.nome());
        e.setPreco(dto.preco());
        e.setQuantidade(dto.quantidade());

        return mapper.toDTO(repo.save(e));
    }

    @Override
    public void deletar(Long id) {
        if(!repo.existsById(id)) {
            throw new ResourceNotFoundException("Produto não encontrado");
        }
        repo.deleteById(id);
    }
}
