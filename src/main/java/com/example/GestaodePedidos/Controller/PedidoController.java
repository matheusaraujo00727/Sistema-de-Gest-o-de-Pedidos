package com.example.GestaodePedidos.Controller;

import com.example.GestaodePedidos.Model.Pedido;
import com.example.GestaodePedidos.Model.PedidoStatus;
import com.example.GestaodePedidos.Service.PedidoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    private final PedidoService service;

    public PedidoController(PedidoService service) {
        this.service = service;
    }

    @PostMapping
    public Pedido criar(@RequestBody Pedido pedido) {
        return service.criarPedido(pedido);
    }


    @GetMapping
    public List<Pedido> listar(){
        return service.listar();
    }

    @GetMapping("/{id}")
    public Pedido buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @GetMapping("/buscar-completo")
    public List<Pedido> listarCompleto() {
        return service.buscarCompleto();
    }

    @PatchMapping("/{id}/status")
    public Pedido atualizarStatus(@PathVariable Long id,
                                  @RequestParam PedidoStatus status) {
        return service.atualizarStatus(id, status);
    }

    @DeleteMapping("/{id}")
    public void cancelar(@PathVariable Long id) {
        service.cancelar(id);
    }
}


