package com.francochicken.deliveryweb.controller;

import com.francochicken.deliveryweb.model.Producto;
import com.francochicken.deliveryweb.service.ProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/productos")
@CrossOrigin(origins = "*") 
public class ProductoController {

    @Autowired
    private ProductoService productoService;

    
    @GetMapping
    public List<Producto> verCarta() {
        return productoService.obtenerCartaDisponible();
    }

    
    @GetMapping("/buscar")
    public List<Producto> buscar(@RequestParam("q") String palabra) {
        return productoService.buscarProductos(palabra);
    }

    
    @GetMapping("/recomendaciones")
    public List<Producto> recomendaciones() {
        return productoService.obtenerRecomendaciones();
    }

    
    @PostMapping
    public Producto crearProducto(@RequestBody Producto producto) {
        return productoService.guardarProducto(producto);
    }

    
    @PutMapping("/{id}")
    public Producto editarProducto(@PathVariable Long id, @RequestBody Producto producto) {
        return productoService.actualizarProducto(id, producto);
    }

    
    @DeleteMapping("/{id}")
    public Producto eliminarProducto(@PathVariable Long id) {
        return productoService.desactivarProducto(id);
    }
}