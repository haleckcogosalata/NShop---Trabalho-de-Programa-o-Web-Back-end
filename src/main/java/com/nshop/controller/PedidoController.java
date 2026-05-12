package com.nshop.controller;

import com.nshop.model.Pedido;
import com.nshop.repository.PedidoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    @Autowired
    private PedidoRepository repository;

    @PostMapping
    public Pedido criar(@RequestBody Pedido pedido) {
        return repository.save(pedido);
    }

    @GetMapping
    public List<Pedido> listarTodos() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Pedido consultarPorId(@PathVariable Long id) {
        Optional<Pedido> pedido = repository.findById(id);
        if (pedido.isPresent()) {
            return pedido.get();
        }
        return null;
    }

    @DeleteMapping("/{id}")
    public void apagar(@PathVariable Long id) {
        repository.deleteById(id);
    }

    @PutMapping("/{id}")
    public Pedido atualizar(@PathVariable Long id, @RequestBody Pedido pedidoAtualizado) {
        Optional<Pedido> pedidoBanco = repository.findById(id);
        if (pedidoBanco.isPresent()) {
            Pedido pedido = pedidoBanco.get();
            pedido.setClientId(pedidoAtualizado.getClientId());
            pedido.setProdutoId(pedidoAtualizado.getProdutoId());
            pedido.setQuantidade(pedidoAtualizado.getQuantidade());
            return repository.save(pedido);
        }
        return null;
    }
}
