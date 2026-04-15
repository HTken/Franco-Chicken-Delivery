package com.francochicken.deliveryweb.controller;
import com.francochicken.deliveryweb.dto.PedidoRequest;
import com.francochicken.deliveryweb.model.Pedido;
import com.francochicken.deliveryweb.service.PedidoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/pedidos")
@CrossOrigin(origins = "*")
public class PedidoController {
    @Autowired
    private PedidoService pedidoService;
    @PostMapping
    public Pedido registrarCompra(@RequestBody PedidoRequest request) {
        return pedidoService.crearPedido(request);
    }
    @GetMapping("/cliente/{id}")
    public List<Pedido> verHistorial(@PathVariable Long id) {
        return pedidoService.obtenerHistorialCliente(id);
    }
    @GetMapping("/estado/{estado}")
    public List<Pedido> verPedidosPorEstado(@PathVariable String estado) {
        return pedidoService.obtenerPedidosPorEstado(estado);
    }
    @PutMapping("/{id}/estado")
    public Pedido actualizarEstado(@PathVariable Long id, @RequestParam("nuevoEstado") String nuevoEstado) {
        return pedidoService.cambiarEstadoPedido(id, nuevoEstado);
    }
    @PutMapping("/{pedidoId}/delivery/{deliveryId}")
    public Pedido tomarPedido(@PathVariable Long pedidoId, @PathVariable Long deliveryId) {
        return pedidoService.asignarDelivery(pedidoId, deliveryId);
    }
    @GetMapping
    public List<Pedido> verTodosLosPedidos() {
        return pedidoService.obtenerTodosLosPedidos();
    }
}