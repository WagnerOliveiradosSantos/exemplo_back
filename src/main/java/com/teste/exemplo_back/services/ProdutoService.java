package com.teste.exemplo_back.services;


import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.teste.exemplo_back.model.Produto;
import com.teste.exemplo_back.repository.ProdutoRepository;

@Service
public class ProdutoService {
    
    @Autowired
    private ProdutoRepository produtoRepository;

    /**
     * Metodo para retornar uma lista de produtos.
     * @return lista de produtos.
     */
    public List<Produto> obterTodos(){
        //Se houvesse uma regra de negocio, ficaria aqui.
        return produtoRepository.obterTodos();
    }

    /**
     * Metodo que retorna o produto encontrado pelo seu Id
     * @param id do produto que será localizado
     * @return Retorna um produto caso seja encontrado.
     */
    public Optional<Produto> obterPorId(Integer id) {
        return produtoRepository.obterPorId(id);
    }

    /**
     * Metodo para adicionar produtos na lista.
     * @param produto que será adicionado.
     * @return Retorna o produto que foi adicionado na lista.
     */
    public Produto adicionar(Produto produto) {
        //Poderia ter uma regra de negocio para validar o produto.
        return produtoRepository.adicionar(produto);
    }

     /**
     * Metodo para deletar o produto por Id.
     * @param id do produro a ser deletado.
     */
    public void deletar(Integer id) {
        //Poderia ter uma logica de validação.
        produtoRepository.deletar(id);
    }

    /**
     * Metodo para atualizar o produo na lista
     * @param produto que será atualizado
     * @param id do produto
     * @return o produto após atualizar a lista.
     */
    public Produto atualizar(Integer id, Produto produto){

        //Ter alguma validação no Id
        produto.setId(id);

        return produtoRepository.atualizar(produto);
    }

}
