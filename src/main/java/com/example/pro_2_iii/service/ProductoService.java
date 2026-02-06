package com.example.pro_2_iii.service;
import com.example.pro_2_iii.model.Producto;
import com.example.pro_2_iii.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProductoService {

    @Autowired
    private ProductoRepository repositorio;

    public List<Producto> listarTodos() {
        return repositorio.findAll(); // Método mágico de JPA (SELECT * FROM)
    }

    public Producto guardar(Producto p) {
        return repositorio.save(p); // Método mágico de JPA (INSERT o UPDATE)
    }
}