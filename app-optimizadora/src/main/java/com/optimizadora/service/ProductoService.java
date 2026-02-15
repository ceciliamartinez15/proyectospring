package com.optimizadora.service;

import com.optimizadora.model.Producto;
import com.optimizadora.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductoService {

    @Autowired
    private ProductoRepository productoRepository;

    /**
     * Obtiene todos los productos.
     * @Cacheable: La primera vez tarda 3s, las siguientes es instantáneo.
     */
    @Cacheable(value = "productos")
    public List<Producto> obtenerTodos() {
        try {
            // Simulación intencional de proceso lento para probar el caché
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return productoRepository.findAll();
    }

    /**
     * Guarda un producto en MySQL.
     * @CacheEvict: Elimina la lista vieja de Redis para que al recargar
     * la página se vean los datos actualizados.
     */
    @CacheEvict(value = "productos", allEntries = true)
    public Producto guardar(Producto producto) {
        return productoRepository.save(producto);
    }

    /**
     * Obtiene productos con paginación.
     */
    public Page<Producto> obtenerPaginados(int pagina, int tamaño) {
        Pageable pageable = PageRequest.of(pagina, tamaño);
        return productoRepository.findAll(pageable);
    }

    /**
     * Consulta optimizada usando el método personalizado del repositorio.
     */
    public List<Producto> obtenerPorPrecio(Double precio) {
        return productoRepository.buscarPorPrecioMayor(precio);
    }
}