package com.tecsup.Lab06.controller;
import com.tecsup.Lab06.model.Libro;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/libros")
public class LibroController {

    private List<Libro> libros = new ArrayList<>();

    @GetMapping
    public List<Libro> listar() {
        return libros;
    }

    @PostMapping
    public Libro registrar(@RequestBody Libro libro) {

        libros.add(libro);

        return libro;
    }

    @PutMapping("/{id}")
    public String actualizar(
            @PathVariable Long id,
            @RequestBody Libro libroActualizado) {

        for (Libro libro : libros) {

            if (libro.getId().equals(id)) {

                libro.setTitulo(libroActualizado.getTitulo());
                libro.setAutor(libroActualizado.getAutor());

                return "Libro actualizado";
            }
        }

        return "Libro no encontrado";
    }

    @DeleteMapping("/{id}")
    public String eliminar(@PathVariable Long id) {

        libros.removeIf(libro -> libro.getId().equals(id));

        return "Libro eliminado";
    }
}