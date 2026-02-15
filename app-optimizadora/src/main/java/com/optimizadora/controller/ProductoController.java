package com.optimizadora.controller;

import com.optimizadora.model.Producto;
import com.optimizadora.service.ProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/productos")
public class ProductoController {

    @Autowired
    private ProductoService productoService;

    // Método con cache
    @GetMapping
    public List<Producto> listar() {
        return productoService.obtenerTodos();
    }

    // Paginación
    @GetMapping("/paginado")
    public Page<Producto> paginado(
            @RequestParam int pagina,
            @RequestParam int tamaño) {

        return productoService.obtenerPaginados(pagina, tamaño);
    }

    // Consulta optimizada
    @GetMapping("/precio/{precio}")
    public List<Producto> porPrecio(@PathVariable Double precio) {
        return productoService.obtenerPorPrecio(precio);
    }
    @PostMapping
    public Producto crear(@RequestBody Producto producto) {
        return productoService.guardar(producto);
    }
}
