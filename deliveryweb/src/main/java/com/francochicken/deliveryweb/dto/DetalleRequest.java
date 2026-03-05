package com.francochicken.deliveryweb.dto;

import lombok.Data;

@Data
public class DetalleRequest {
    private Long productoId;
    private Integer cantidad;
}