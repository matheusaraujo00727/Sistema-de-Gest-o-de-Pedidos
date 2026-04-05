package com.example.GestaodePedidos.Service;

import com.example.GestaodePedidos.Model.Cliente;
import com.example.GestaodePedidos.Repository.ClienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteService {

    private final ClienteRepository repository;

    public ClienteService(ClienteRepository repository) {
        this.repository = repository;
    }

    public Cliente salvar(Cliente cliente) {
        repository.findByEmail(cliente.getEmail())
                .ifPresent(c -> {
                    throw new RuntimeException("Email já cadastrado");
                });

        return repository.save(cliente);
    }

    public List<Cliente> listar() {
        return repository.findAll();
    }

    public List<Cliente> buscarPorNome(String nome) {
        return repository.buscarPorNome(nome);
    }

    public List<Cliente> clientesComPedidos() {
        return repository.clientesComPedidos();
    }

    public Cliente buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));
    }

    public Cliente atualizar(Long id, Cliente clienteAtualizado) {

        Cliente cliente = buscarPorId(id);

        if (!cliente.getEmail().equals(clienteAtualizado.getEmail())) {
            repository.findByEmail(clienteAtualizado.getEmail())
                    .ifPresent(c -> {
                        throw new RuntimeException("Email já cadastrado");
                    });
        }

        cliente.setNome(clienteAtualizado.getNome());
        cliente.setEmail(clienteAtualizado.getEmail());

        return repository.save(cliente);
    }

    public void deletar(Long id) {
        Cliente cliente = buscarPorId(id);
        repository.delete(cliente);
    }
}
