package com.francochicken.deliveryweb.repository;

import com.francochicken.deliveryweb.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {
    
    List<Producto> findByEstadoDisponibleTrue();
    
    
    List<Producto> findByNombreContainingIgnoreCaseAndEstadoDisponibleTrue(String nombre);
    
    
    List<Producto> findByCategoriaAndEstadoDisponibleTrue(String categoria);
}