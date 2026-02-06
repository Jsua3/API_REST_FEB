package com.example.pro_2_iii.controller;

import com.example.pro_2_iii.model.Categoria;
import com.example.pro_2_iii.service.CategoriaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/categorias")
public class CategoriaController {

    @Autowired
    private CategoriaService servicio;

    @GetMapping
    public List<Categoria> listar() {
        return servicio.listarTodas();
    }

    @GetMapping("/{id}")
    public Categoria obtener(@PathVariable Long id) {
        return servicio.obtenerPorId(id);
    }

    @PostMapping
    public Categoria guardar(@RequestBody Categoria c) {
        return servicio.guardar(c);
    }

    @PutMapping("/{id}")
    public Categoria actualizar(@PathVariable Long id, @RequestBody Categoria c) {
        Categoria existente = servicio.obtenerPorId(id);
        if (existente != null) {
            existente.setNombre(c.getNombre());
            return servicio.guardar(existente);
        }
        return null;
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        servicio.eliminar(id);
    }
}
