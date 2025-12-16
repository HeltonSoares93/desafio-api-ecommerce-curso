package com.e_commerce_desafio.api_desafio_tecnico.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.e_commerce_desafio.api_desafio_tecnico.model.Produto;
import com.e_commerce_desafio.api_desafio_tecnico.repository.ProdutoRepository;

@Service
public class ProdutoService {

  @Autowired
  private ProdutoRepository repository;

  public List<Produto> findAllProdutos() {
    return repository.findAll();
  }

  public Optional<Produto> findById(Long id) {
    return repository.findById(id);
  }

  public void deleteProduto(Long id) {
    repository.deleteById(id);
  }

  public Produto salvarProduto(Produto produto) {
    return repository.save(produto);
  }

  // public Double calcularValorTotal(Produto produto) {

  // double valorTotal = produto.getPreco();
  // double valorCalculado = 0.0;
  // if (produto.getPreco() > 200) {
  // valorCalculado = valorTotal - (produto.getPreco() * 0.10);
  // }
  // return valorCalculado;
  // }

}
