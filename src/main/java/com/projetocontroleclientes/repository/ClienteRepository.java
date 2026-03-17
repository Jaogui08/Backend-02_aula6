package com.projetocontroleclientes.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.projetocontroleclientes.entity.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long>{

}
