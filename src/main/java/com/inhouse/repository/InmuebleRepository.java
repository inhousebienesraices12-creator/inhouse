package com.inhouse.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.inhouse.model.Inmueble;

@Repository
public interface InmuebleRepository
        extends JpaRepository<Inmueble, Long> {

}