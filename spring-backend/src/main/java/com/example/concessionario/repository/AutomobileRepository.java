package com.example.concessionario.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.concessionario.model.Automobile;

public interface AutomobileRepository extends JpaRepository<Automobile, Long> {

    List<Automobile> findByCategoriaIgnoreCase(String categoria);

    List<Automobile> findByMarcaContainingIgnoreCase(String marca);
}
