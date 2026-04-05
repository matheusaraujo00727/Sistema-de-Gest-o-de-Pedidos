package com.example.GestaodePedidos.Repository;

import com.example.GestaodePedidos.Model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {

    @Query("SELECT p FROM Produto p WHERE p.nome LIKE %:nome%")
    List<Produto> buscarPorNome(String nome);

    @Query("SELECT p FROM Produto p")
    List<Produto> buscarProdutosComItens();
}
