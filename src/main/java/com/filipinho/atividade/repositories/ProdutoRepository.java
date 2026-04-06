package com.filipinho.atividade.repositories;

import com.filipinho.atividade.entities.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {

}
