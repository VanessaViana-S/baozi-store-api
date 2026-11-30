package br.com.baozi.store.controller;

import br.com.baozi.store.model.Pedido;
import br.com.baozi.store.repository.PedidoRepository;
import br.com.baozi.store.repository.ClienteRepository;
import br.com.baozi.store.repository.ProdutoRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {
    private final PedidoRepository repository;
    private final ClienteRepository clientes;
    private final ProdutoRepository produtos;

    public PedidoController(PedidoRepository repository, ClienteRepository clientes, ProdutoRepository produtos) {
        this.repository = repository; this.clientes = clientes; this.produtos = produtos;
    }
    @PostMapping
    public ResponseEntity<?> criar(@RequestBody Pedido pedido) {
        if (pedido.getClienteId() == null || !clientes.existsById(pedido.getClienteId()))
            return ResponseEntity.badRequest().body("Cliente informado não existe.");
        if (pedido.getProdutoId() == null || !produtos.existsById(pedido.getProdutoId()))
            return ResponseEntity.badRequest().body("Produto informado não existe.");
        if (pedido.getQuantidade() == null || pedido.getQuantidade() <= 0)
            return ResponseEntity.badRequest().body("A quantidade deve ser maior que zero.");
        Pedido salvo = repository.save(pedido);
        return ResponseEntity.created(URI.create("/pedidos/" + salvo.getId())).body(salvo);
    }
    @GetMapping
    public List<Pedido> listar() { return repository.findAll(); }
    @GetMapping("/{id}")
    public ResponseEntity<Pedido> buscar(@PathVariable Long id) {
        return repository.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }
    @PutMapping("/{id}")
    public ResponseEntity<?> atualizar(@PathVariable Long id, @RequestBody Pedido dados) {
        if (dados.getClienteId() == null || !clientes.existsById(dados.getClienteId()))
            return ResponseEntity.badRequest().body("Cliente informado não existe.");
        if (dados.getProdutoId() == null || !produtos.existsById(dados.getProdutoId()))
            return ResponseEntity.badRequest().body("Produto informado não existe.");
        if (dados.getQuantidade() == null || dados.getQuantidade() <= 0)
            return ResponseEntity.badRequest().body("A quantidade deve ser maior que zero.");
        return repository.findById(id).map(atual -> {
            atual.setClienteId(dados.getClienteId()); atual.setProdutoId(dados.getProdutoId());
            atual.setQuantidade(dados.getQuantidade());
            return ResponseEntity.ok(repository.save(atual));
        }).orElse(ResponseEntity.notFound().build());
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        if (!repository.existsById(id)) return ResponseEntity.notFound().build();
        repository.deleteById(id); return ResponseEntity.noContent().build();
    }
}
