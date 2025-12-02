package com.alelop.optica.service;

import com.alelop.optica.model.Producto;
import java.util.List;

public interface ProductoService {
    List<Producto> listar();
    Producto crear(Producto p);
    Producto actualizar(Long id, Producto p);
    void eliminar(Long id);
    Producto buscar(Long id);
    }