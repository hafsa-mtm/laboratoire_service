package com.example.chercheur_service.service;

import com.example.chercheur_service.entities.Chercheur;
import com.example.chercheur_service.feign.EnseignantRestFeign;
import com.example.chercheur_service.module.Enseignant;
import com.example.chercheur_service.repo.ChercheurRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChercheurService {

    private final ChercheurRepository repository;
    private final EnseignantRestFeign enseignantFeign;

    public ChercheurService(ChercheurRepository repository, EnseignantRestFeign enseignantFeign) {
        this.repository = repository;
        this.enseignantFeign = enseignantFeign;
    }

    public Chercheur Create_Chercheur(Chercheur chercheur) {
        // Optional: verify enseignant exists via Feign
        Enseignant enseignant = enseignantFeign.Enseignant_ByID(chercheur.getEnseignantId());
        if (enseignant == null) throw new RuntimeException("Enseignant not found");
        return repository.save(chercheur);
    }

    public List<Chercheur> GetALL_Chercheur() {
        return repository.findAll();
    }

    public Chercheur Get_ChercheurById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Chercheur Update_Chercheur(Long id, Chercheur c) {
        Chercheur chercheur = repository.findById(id).orElseThrow();
        chercheur.setNom(c.getNom());
        chercheur.setEmail(c.getEmail());
        chercheur.setEnseignantId(c.getEnseignantId());
        return repository.save(chercheur);
    }

    public void Delete_Chercheur(Long id) {
        repository.deleteById(id);
    }

    public long getNombreDeChercheurParEnseignant(Long enseignantId) {
        return repository.findByEnseignantId(enseignantId).size();
    }

    public Chercheur Get_ChercheurByEmail(String email){
        return repository.findByEmail(email);
    }
}

