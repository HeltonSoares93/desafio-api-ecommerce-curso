package com.e_commerce_desafio.api_desafio_tecnico.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.e_commerce_desafio.api_desafio_tecnico.model.Pedido;
import com.e_commerce_desafio.api_desafio_tecnico.model.Produto;
import com.e_commerce_desafio.api_desafio_tecnico.repository.PedidoRepository;

@Service
public class PedidoService {

  @Autowired
  private PedidoRepository repository;

  public List<Pedido> findAllPedidos() {
    return repository.findAll();
  }

  public Optional<Pedido> findById(Long id) {
    return repository.findById(id);
  }

  public void deletePedido(Long id) {
    repository.deleteById(id);
  }

  public Pedido salvarPedido(Pedido pedido) {
    double valorTotal = 0;
    double valorComDesconto = 0.0;
    for (Produto p : pedido.getProdutos()) {
      valorTotal += p.getPreco();

      if (valorTotal > 200) {
        valorComDesconto = valorTotal - (valorTotal * 0.10);
        pedido.setValorTotal(valorComDesconto);

        return repository.save(pedido);
      }
    }
    pedido.setValorTotal(valorTotal);
    return repository.save(pedido);
  }
}
