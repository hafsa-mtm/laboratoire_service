package com.example.chercheur_service.repo;

import com.example.chercheur_service.entities.Chercheur;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ChercheurRepository extends JpaRepository<Chercheur, Long> {
    Chercheur findByEmail(String email);
    List<Chercheur> findByEnseignantId(Long enseignantId);
}
