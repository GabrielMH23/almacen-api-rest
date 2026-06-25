package com.gabriel.almacen_api;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

// Al heredar de JpaRepository, Spring Boot nos regala los métodos .save(), .findAll(), etc.
public interface MaterialRepository extends JpaRepository<Material, Long> {

    List<Material> findByNombreContainingIgnoreCase(String nombre);

}