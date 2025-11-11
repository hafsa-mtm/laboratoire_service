package com.example.projet_service.service;

import com.example.projet_service.entities.Projet;
import com.example.projet_service.feign.ChercheurRestFeign;
import com.example.projet_service.feign.EnseignantRestFeign;
import com.example.projet_service.module.Chercheur;
import com.example.projet_service.module.Enseignant;
import com.example.projet_service.repository.ProjetRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProjetService {

    private final ProjetRepository repository;
    private final ChercheurRestFeign chercheurFeign;
    private final EnseignantRestFeign enseignantFeign;

    public ProjetService(ProjetRepository repository,
                         ChercheurRestFeign chercheurFeign,
                         EnseignantRestFeign enseignantFeign) {
        this.repository = repository;
        this.chercheurFeign = chercheurFeign;
        this.enseignantFeign = enseignantFeign;
    }

    public Projet Create_Projet(Projet projet) {
        // Verify Chercheur exists
        Chercheur chercheur = chercheurFeign.Chercheur_ByID(projet.getChercheurId());
        if (chercheur == null) throw new RuntimeException("Chercheur not found");

        // Verify Enseignant exists
        Enseignant enseignant = enseignantFeign.Enseignant_ByID(projet.getEnseignantId());
        if (enseignant == null) throw new RuntimeException("Enseignant not found");

        return repository.save(projet);
    }

    public List<Projet> GetALL_Projets() {
        return repository.findAll();
    }

    public Projet Get_ProjetById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Projet Update_Projet(Long id, Projet p) {
        Projet projet = repository.findById(id).orElseThrow();
        projet.setTitre(p.getTitre());
        projet.setDescription(p.getDescription());
        projet.setChercheurId(p.getChercheurId());
        projet.setEnseignantId(p.getEnseignantId());
        return repository.save(projet);
    }

    public void Delete_Projet(Long id) {
        repository.deleteById(id);
    }

    public long getNombreDeProjetParChercheur(Long chercheurId) {
        return repository.findByChercheurId(chercheurId).size();
    }

    public long getNombreDeProjetParEnseignant(Long enseignantId) {
        return repository.findByEnseignantId(enseignantId).size();
    }
}