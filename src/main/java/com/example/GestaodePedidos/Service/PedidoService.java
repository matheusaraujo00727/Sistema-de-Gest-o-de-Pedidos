package com.example.GestaodePedidos.Service;

import com.example.GestaodePedidos.Model.ItensPedido;
import com.example.GestaodePedidos.Model.Pedido;
import com.example.GestaodePedidos.Model.PedidoStatus;
import com.example.GestaodePedidos.Model.Produto;
import com.example.GestaodePedidos.Repository.PedidoRepository;
import com.example.GestaodePedidos.Repository.ProdutoRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final ProdutoRepository produtoRepository;

    public PedidoService(PedidoRepository pedidoRepository,
                         ProdutoRepository produtoRepository) {
        this.pedidoRepository = pedidoRepository;
        this.produtoRepository = produtoRepository;
    }

    public List<Pedido> listar() {
        return pedidoRepository.findAll();
    }

    public List<Pedido> buscarCompleto() {
        return pedidoRepository.buscarCompleto();
    }

    public Pedido atualizarStatus(Long id, PedidoStatus novoStatus){

        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido não encontrado"));

        PedidoStatus atual = pedido.getStatus();

        if (novoStatus.ordinal() < atual.ordinal()) {
            throw new RuntimeException("Não pode voltar status");
        }

        if (novoStatus.ordinal() > atual.ordinal() + 1) {
            throw new RuntimeException("Não pode pular etapas");
        }

        if (novoStatus == PedidoStatus.CANCELADO && atual != PedidoStatus.CRIADO) {
            throw new RuntimeException("Só pode cancelar pedidos CRIADOS");
        }

        pedido.setStatus(novoStatus);

        return pedidoRepository.save(pedido);
    }

    public void cancelar(Long id) {

        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido não encontrado"));

        if (pedido.getStatus() != PedidoStatus.CRIADO) {
            throw new RuntimeException("Só pode cancelar pedidos CRIADOS");
        }

        pedido.setStatus(PedidoStatus.CANCELADO);

        pedidoRepository.save(pedido);
    }

    public Pedido buscarPorId(Long id) {
        return pedidoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido não encontrado"));
    }

    @Transactional
    public Pedido criarPedido(Pedido pedido) {

        pedido.setData(LocalDateTime.now());
        pedido.setStatus(PedidoStatus.CRIADO);

        BigDecimal total = BigDecimal.ZERO;

        for (ItensPedido item : pedido.getItens()) {

            Produto produto = produtoRepository.findById(item.getProduto().getId())
                    .orElseThrow(() -> new RuntimeException("Produto não encontrado"));

            if (produto.getEstoque() < item.getQuantidade()) {
                throw new RuntimeException("Estoque insuficiente");
            }

            produto.setEstoque(produto.getEstoque() - item.getQuantidade());

            item.setPrecoUnitario(produto.getPreco());
            item.setPedido(pedido);

            total = total.add(
                    produto.getPreco().multiply(BigDecimal.valueOf(item.getQuantidade()))
            );
        }

        pedido.setTotal(total);

        return pedidoRepository.save(pedido);
    }
}
