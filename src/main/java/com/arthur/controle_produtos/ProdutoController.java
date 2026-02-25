package com.arthur.controle_produtos;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    @Autowired
    private ProdutoRepository produtoRepository;

    @GetMapping
    public List<Produto> listar() {
        return produtoRepository.findAll();
    }

    @PostMapping
    public ResponseEntity<Produto> criar(@RequestBody Produto produto) {
        if (produto.getNome() == null || produto.getPreco() == null) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.ok(produtoRepository.save(produto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Produto> buscar(@PathVariable Long id) {
        return produtoRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Produto> atualizar(@PathVariable Long id, @RequestBody Produto produto) {
        return produtoRepository.findById(id)
                .map(existente -> {
                    existente.setNome(produto.getNome());
                    existente.setDescricao(produto.getDescricao());
                    existente.setPreco(produto.getPreco());
                    existente.setQuantidade(produto.getQuantidade());
                    return ResponseEntity.ok(produtoRepository.save(existente));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deletar(@PathVariable Long id) {
        return produtoRepository.findById(id)
                .map(existente -> {
                    produtoRepository.deleteById(id);
                    return ResponseEntity.ok("Produto deletado com sucesso!");
                })
                .orElse(ResponseEntity.notFound().build());
    }
}