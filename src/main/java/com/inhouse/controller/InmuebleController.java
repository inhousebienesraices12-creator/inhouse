package com.inhouse.controller;

import com.inhouse.model.Inmueble;
import com.inhouse.service.InmuebleService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/inmuebles")
@CrossOrigin("*")
public class InmuebleController {

    private final InmuebleService service;

    public InmuebleController(InmuebleService service) {
        this.service = service;
    }

    // LISTAR TODOS
    @GetMapping
    public List<Inmueble> listar() {
        return service.listar();
    }

    // GUARDAR
    @PostMapping
    public Inmueble guardar(@RequestBody Inmueble inmueble) {
        return service.guardar(inmueble);
    }

    // BUSCAR POR ID
    @GetMapping("/{id}")
    public Inmueble buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }
}