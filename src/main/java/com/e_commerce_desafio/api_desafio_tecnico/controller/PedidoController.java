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

import com.e_commerce_desafio.api_desafio_tecnico.model.Pedido;
import com.e_commerce_desafio.api_desafio_tecnico.service.PedidoService;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

  @Autowired
  private PedidoService service;

  @GetMapping
  public ResponseEntity<List<Pedido>> findAll() {
    return ResponseEntity.ok().body(service.findAllPedidos());
  }

  @GetMapping("/{id}")
  public ResponseEntity<Pedido> findByIdPedido(@PathVariable("id") Long id) {
    Optional<Pedido> PedidoExiste = service.findById(id);
    if (PedidoExiste.isEmpty()) {
      return ResponseEntity.notFound().build();
    }
    return ResponseEntity.ok().body(PedidoExiste.get());
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> deletePedido(@PathVariable Long id) {
    Optional<Pedido> PedidoExiste = service.findById(id);
    if (PedidoExiste.isEmpty()) {
      return ResponseEntity.notFound().build();
    }
    service.deletePedido(id);
    return ResponseEntity.noContent().build();
  }

  @PutMapping("/{id}")
  public ResponseEntity<Pedido> atualizarPedido(@PathVariable("id") Long id, @RequestBody Pedido Pedido) {
    Optional<Pedido> PedidoExiste = service.findById(id);
    if (PedidoExiste.isEmpty()) {
      return ResponseEntity.notFound().build();
    }
    Pedido.setId(id);

    return ResponseEntity.ok().body(service.salvarPedido(Pedido));
  }

  @PostMapping
  public ResponseEntity<Pedido> salvarPedido(@RequestBody Pedido pedido) {

    return ResponseEntity.status(HttpStatus.CREATED).body(service.salvarPedido(pedido));
  }

}
