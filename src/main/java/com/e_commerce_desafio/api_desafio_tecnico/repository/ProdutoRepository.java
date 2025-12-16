package com.e_commerce_desafio.api_desafio_tecnico.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.e_commerce_desafio.api_desafio_tecnico.model.Produto;

@Repository
public interface ProdutoRepository extends JpaRepository<Produto, Long> {

}
