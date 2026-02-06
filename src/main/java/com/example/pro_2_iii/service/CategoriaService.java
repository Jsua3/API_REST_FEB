package com.example.pro_2_iii.service;

import com.example.pro_2_iii.model.Categoria;
import com.example.pro_2_iii.repository.CategoriaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CategoriaService {

    @Autowired
    private CategoriaRepository repositorio;

    public List<Categoria> listarTodas() {
        return repositorio.findAll();
    }

    public Categoria obtenerPorId(Long id) {
        return repositorio.findById(id).orElse(null);
    }

    public Categoria guardar(Categoria c) {
        return repositorio.save(c);
    }

    public void eliminar(Long id) {
        repositorio.deleteById(id);
    }
}
