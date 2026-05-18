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

    public Inmueble guardar(Inmueble inmueble) {
        return repository.save(inmueble);
    }

    public List<Inmueble> listar() {
        return repository.findAll();
    }

    public Inmueble actualizar(Long id, Inmueble datos) {

        Inmueble inmueble =
                repository.findById(id).orElse(null);

        if (inmueble != null) {
            inmueble.setNombre(datos.getNombre());
            inmueble.setDireccion(datos.getDireccion());
            inmueble.setPrecio(datos.getPrecio());
            inmueble.setTipo(datos.getTipo());

            return repository.save(inmueble);
        }

        return null;
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}