package com.francochicken.deliveryweb.service;

import com.francochicken.deliveryweb.dto.DetalleRequest;
import com.francochicken.deliveryweb.dto.PedidoRequest;
import com.francochicken.deliveryweb.model.DetallePedido;
import com.francochicken.deliveryweb.model.Pedido;
import com.francochicken.deliveryweb.model.Producto;
import com.francochicken.deliveryweb.model.Usuario;
import com.francochicken.deliveryweb.repository.PedidoRepository;
import com.francochicken.deliveryweb.repository.ProductoRepository;
import com.francochicken.deliveryweb.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PedidoService {

    @Autowired
    private PedidoRepository pedidoRepository;
    @Autowired
    private ProductoRepository productoRepository;
    @Autowired
    private UsuarioRepository usuarioRepository;

    
    public Pedido crearPedido(PedidoRequest request) {
        
        Usuario cliente = usuarioRepository.findById(request.getClienteId())
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));

        Pedido pedido = new Pedido();
        pedido.setCliente(cliente);
        pedido.setEstado("PENDIENTE"); 
        pedido.setDireccionEntrega(request.getDireccionEntrega());
        pedido.setLatitud(request.getLatitud());
        pedido.setLongitud(request.getLongitud());

        pedido.setMetodoPago(request.getMetodoPago());

        double totalCosto = 0.0;
        List<DetallePedido> listaDetalles = new ArrayList<>();

        
        for (DetalleRequest det : request.getDetalles()) {
            Producto producto = productoRepository.findById(det.getProductoId())
                    .orElseThrow(() -> new RuntimeException("Producto no existe"));

            DetallePedido detalle = new DetallePedido();
            detalle.setPedido(pedido);
            detalle.setProducto(producto);
            detalle.setCantidad(det.getCantidad());
            detalle.setPrecioUnitario(producto.getPrecio());
            
            double subtotal = producto.getPrecio() * det.getCantidad();
            detalle.setSubtotal(subtotal);

            listaDetalles.add(detalle);
            totalCosto += subtotal;
        }

        pedido.setDetalles(listaDetalles);
        pedido.setTotal(totalCosto);

        
        return pedidoRepository.save(pedido);
    }

    
    public List<Pedido> obtenerHistorialCliente(Long clienteId) {
        return pedidoRepository.findByClienteId(clienteId);
    }

    
    public List<Pedido> obtenerPedidosPorEstado(String estado) {
        return pedidoRepository.findByEstado(estado);
    }
    

    public Pedido cambiarEstadoPedido(Long pedidoId, String nuevoEstado) {
        Pedido pedido = pedidoRepository.findById(pedidoId).orElseThrow();
        pedido.setEstado(nuevoEstado);
        return pedidoRepository.save(pedido);
    }


    public Pedido asignarDelivery(Long pedidoId, Long deliveryId) {
        Pedido pedido = pedidoRepository.findById(pedidoId)
                .orElseThrow(() -> new RuntimeException("Pedido no existe"));
                
        Usuario repartidor = usuarioRepository.findById(deliveryId)
                .orElseThrow(() -> new RuntimeException("Repartidor no existe"));

        
        pedido.setDelivery(repartidor);
        pedido.setEstado("EN_CAMINO");
        
        return pedidoRepository.save(pedido);
        
    }
    public List<Pedido> obtenerTodosLosPedidos() { return pedidoRepository.findAll(); }
}