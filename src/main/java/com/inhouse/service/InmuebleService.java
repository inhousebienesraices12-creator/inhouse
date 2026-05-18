package com.inhouse.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.inhouse.model.Inmueble;
import com.inhouse.repository.InmuebleRepository;

@Service
public class InmuebleService {

    private final InmuebleRepository repository;

    public InmuebleService(InmuebleRepository repository) {
        this.repository = repository;
    }

    public List<Inmueble> listar() {
        return repository.findAll();
    }

    public Inmueble guardar(Inmueble inmueble) {
        return repository.save(inmueble);
    }

    public Inmueble buscarPorId(Long id) {
        return repository.findById(id).orElse(null);
    }
}