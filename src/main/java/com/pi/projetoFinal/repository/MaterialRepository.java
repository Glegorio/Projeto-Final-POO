package com.pi.projetoFinal.repository;

import java.util.List;

import com.pi.projetoFinal.model.Material;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MaterialRepository extends JpaRepository<Material, Long> {

    List<Material> findByNomeContainingIgnoreCase(String nome);
}
