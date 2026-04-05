package com.example.GestaodePedidos.Repository;

import com.example.GestaodePedidos.Model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface ClienteRepository extends JpaRepository<Cliente, Long>{
    Optional<Cliente> findByEmail(String email);

    @Query("SELECT c FROM Cliente c WHERE c.nome = :nome")
    List<Cliente> buscarPorNome(String nome);

    @Query("SELECT c FROM Cliente c WHERE c.nome LIKE %:nome%")
    List<Cliente> buscarPorNomeContendo(String nome);

    @Query("SELECT DISTINCT c FROM Cliente c LEFT JOIN FETCH c.pedidos")
    List<Cliente> clientesComPedidos();

}
