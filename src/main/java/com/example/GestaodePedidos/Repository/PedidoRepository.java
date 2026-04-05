package com.example.GestaodePedidos.Repository;

import com.example.GestaodePedidos.Model.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {

    @Query("SELECT DISTINCT p FROM Pedido p " +
            "LEFT JOIN FETCH p.cliente " +
            "LEFT JOIN FETCH p.itens i " +
            "LEFT JOIN FETCH i.produto")
    List<Pedido> buscarCompleto();
}
