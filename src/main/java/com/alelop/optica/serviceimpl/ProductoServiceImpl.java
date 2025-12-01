package com.alelop.optica.serviceimpl;

import com.alelop.optica.model.Producto;
import com.alelop.optica.repository.ProductoRepository;
import com.alelop.optica.service.ProductoService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductoServiceImpl implements ProductoService {

    private final ProductoRepository repo;

    public ProductoServiceImpl(ProductoRepository repo) {
        this.repo = repo;
    }

    @Override
    public List<Producto> listar() {
        return repo.findAll();
    }

    @Override
    public Producto crear(Producto p) {
        return repo.save(p);
    }

    @Override
    public Producto actualizar(Long id, Producto p) {
        Producto actual = repo.findById(id).orElseThrow();
        actual.setNombre(p.getNombre());
        actual.setPrecio(p.getPrecio());
        actual.setTipo(p.getTipo());
        return repo.save(actual);
    }

    @Override
    public void eliminar(Long id) {
        repo.deleteById(id);
    }

    @Override
    public Producto buscar(Long id) {
        return repo.findById(id).orElseThrow();
    }
}
