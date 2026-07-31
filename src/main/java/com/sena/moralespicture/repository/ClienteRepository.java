package com.sena.moralespicture.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sena.moralespicture.model.Cliente;

// Repositorio que permite guardar, listar y consultar clientes en MySQL.
public interface ClienteRepository extends JpaRepository<Cliente, Integer> {
}
