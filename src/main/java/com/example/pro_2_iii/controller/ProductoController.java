package com.example.pro_2_iii.controller;
import com.example.pro_2_iii.model.Producto;
import com.example.pro_2_iii.service.ProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    @Autowired
    private ProductoService servicio;

    @GetMapping
    public List<Producto> listar() {
        return servicio.listarTodos();
    }

    @PostMapping
    public Producto guardar(@RequestBody Producto p) {
        return servicio.guardar(p);
    }
}