package com.tecsup.Lab06.controller;

import org.springframework.web.bind.annotation.*;

import com.tecsup.Lab06.model.Producto;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/productos")
public class ProductoController {

    private List<Producto> productos = new ArrayList<>();

    @GetMapping
    public List<Producto> listar() {
        return productos;
    }

    @PostMapping
    public Producto registrar(@RequestBody Producto producto) {

        productos.add(producto);

        return producto;
    }

    @DeleteMapping("/{id}")
    public String eliminar(@PathVariable Long id) {

        productos.removeIf(p -> p.getId().equals(id));

        return "Producto eliminado";
    }
}
