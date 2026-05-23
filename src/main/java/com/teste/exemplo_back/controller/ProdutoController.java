package com.teste.exemplo_back.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.teste.exemplo_back.model.Produto;
import com.teste.exemplo_back.services.ProdutoService;

@RestController
@RequestMapping("/api/produtos")
public class ProdutoController {
    
    @Autowired
    private ProdutoService produtoService;

    /**
     * Metodo para retornar todos os produtos
     * @return
     */
    @GetMapping
    public List<Produto> obterTodos() {
        return produtoService.obterTodos();
    }

    /**
     * Metodo para retornar produtos por ID
     * @param id
     * @return
     */
    @GetMapping("/{id}")
    public Optional<Produto> obterTodos(@PathVariable Integer id) {
        return produtoService.obterPorId(id);
    }


    /**
     * Metodo para adicionar produtos
     * @param produto
     * @return
     */
    @PostMapping
    public Produto adicionar(@RequestBody Produto produto) {
        return produtoService.adicionar(produto);
    }

    /**
     * Metodo para deletar
     * @param id
     * @return
     */
    @DeleteMapping("/{id}")
    public String deletar(@PathVariable Integer id) {
        produtoService.deletar(id);
            return "Produto com id: " + id + " foi deleado com sucesso!";
        
    } 

    /**
     * Metodo para atualizar o id
     * @param produto
     * @param id
     * @return
     */
    @PutMapping("/{id}")
    public Produto atualizar(@RequestBody Produto produto, @PathVariable Integer id) {
        return produtoService.atualizar(id, produto);
    }

}
