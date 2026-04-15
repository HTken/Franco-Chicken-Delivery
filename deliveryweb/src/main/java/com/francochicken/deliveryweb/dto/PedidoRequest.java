package com.francochicken.deliveryweb.dto;

import lombok.Data;
import java.util.List;

@Data
public class PedidoRequest {
    private Long clienteId;
    private String direccionEntrega;
    private String latitud;
    private String longitud;
    private List<DetalleRequest> detalles;

    private String metodoPago;
}