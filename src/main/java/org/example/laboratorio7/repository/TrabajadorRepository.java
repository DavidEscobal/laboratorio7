package org.example.laboratorio7.repository;


import org.example.laboratorio7.entity.Trabajadores;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TrabajadorRepository extends JpaRepository<Trabajadores, Integer> {


}