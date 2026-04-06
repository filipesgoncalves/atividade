package com.filipinho.atividade.services;

import com.filipinho.atividade.entities.Produto;
import com.filipinho.atividade.repositories.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProdutoService {

    @Autowired
    private ProdutoRepository produtoRepository;


    public Produto criaProd(Produto produto) {
        return produtoRepository.save(produto);
    }

    public List<Produto> listaProd() {
        return produtoRepository.findAll();
    }

    public Optional<Produto> buscaProd(Long id) {
        return produtoRepository.findById(id);
    }

    public Produto atualizaProd(Long id, Produto produto) {
        Produto entity = produtoRepository.findById(id).get();
        entity.setDescricao(produto.getDescricao());
        entity.setNome(produto.getNome());
        entity.setStatus(produto.getStatus());
        entity.setPreco(produto.getPreco());
        return produtoRepository.save(entity);
    }

    public void deletaProd(Long id)  {
        Optional<Produto> produto = produtoRepository.findById(id);
        produtoRepository.deleteById(id);
    }
}
