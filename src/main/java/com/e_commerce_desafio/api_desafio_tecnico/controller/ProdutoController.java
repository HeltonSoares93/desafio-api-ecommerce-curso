package com.e_commerce_desafio.api_desafio_tecnico.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.e_commerce_desafio.api_desafio_tecnico.model.Produto;
import com.e_commerce_desafio.api_desafio_tecnico.service.ProdutoService;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {

  @Autowired
  public ProdutoService service;

  @GetMapping
  public ResponseEntity<List<Produto>> findAll() {
    return ResponseEntity.ok().body(service.findAllProdutos());
  }

  @GetMapping("/{id}")
  public ResponseEntity<Produto> findByIdProduto(@PathVariable("id") Long id) {
    Optional<Produto> produtoExiste = service.findById(id);
    if (produtoExiste.isEmpty()) {
      return ResponseEntity.notFound().build();
    }
    return ResponseEntity.ok().body(produtoExiste.get());
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> deleteProduto(@PathVariable Long id) {
    Optional<Produto> produtoExiste = service.findById(id);
    if (produtoExiste.isEmpty()) {
      return ResponseEntity.notFound().build();
    }
    service.deleteProduto(id);
    return ResponseEntity.noContent().build();
  }

  @PutMapping("/{id}")
  public ResponseEntity<Produto> atualizarProduto(@PathVariable("id") Long id, @RequestBody Produto produto) {
    Optional<Produto> produtoExiste = service.findById(id);
    if (produtoExiste.isEmpty()) {
      return ResponseEntity.notFound().build();
    }
    produto.setId(id);

    return ResponseEntity.ok().body(service.salvarProduto(produto));
  }

  @PostMapping
  public ResponseEntity<Produto> salvarProduto(@RequestBody Produto produto) {
    return ResponseEntity.status(HttpStatus.CREATED).body(service.salvarProduto(produto));
  }
}
