package com.francochicken.deliveryweb.service;

import com.francochicken.deliveryweb.model.Producto;
import com.francochicken.deliveryweb.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProductoService {

    @Autowired
    private ProductoRepository productoRepository;

    
    public List<Producto> obtenerCartaDisponible() {
        return productoRepository.findByEstadoDisponibleTrue();
    }

    
    public List<Producto> buscarProductos(String palabraClave) {
        return productoRepository.findByNombreContainingIgnoreCaseAndEstadoDisponibleTrue(palabraClave);
    }

    
    public List<Producto> obtenerRecomendaciones() {
        return productoRepository.findByCategoriaAndEstadoDisponibleTrue("Combos");
    }

    
    public Producto guardarProducto(Producto producto) {
        return productoRepository.save(producto);
    }

    
    public Producto actualizarProducto(Long id, Producto productoActualizado) {
        Producto productoExistente = productoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

        
        productoExistente.setNombre(productoActualizado.getNombre());
        productoExistente.setDescripcion(productoActualizado.getDescripcion());
        productoExistente.setPrecio(productoActualizado.getPrecio());
        productoExistente.setStock(productoActualizado.getStock());
        productoExistente.setCategoria(productoActualizado.getCategoria());
        productoExistente.setImagenUrl(productoActualizado.getImagenUrl());
        productoExistente.setEstadoDisponible(productoActualizado.getEstadoDisponible());

        return productoRepository.save(productoExistente);
    }

    
    public Producto desactivarProducto(Long id) {
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));
        
        producto.setEstadoDisponible(false);
        return productoRepository.save(producto);
    }
}