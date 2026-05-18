package com.inhouse.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.inhouse.model.Inmueble;
import com.inhouse.service.InmuebleService;

@RestController
@RequestMapping("/inmuebles")
public class InmuebleController {

    private final InmuebleService service;

    public InmuebleController(InmuebleService service) {
        this.service = service;
    }

    @PostMapping
    public Inmueble guardar(
            @RequestBody Inmueble inmueble) {

        return service.guardar(inmueble);
    }

    @GetMapping
    public List<Inmueble> listar() {
        return service.listar();
    }

    @PutMapping("/{id}")
    public Inmueble actualizar(
            @PathVariable Long id,
            @RequestBody Inmueble inmueble) {

        return service.actualizar(id, inmueble);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}