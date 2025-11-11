package com.example.enseignanat_service.service;

import com.example.enseignanat_service.entities.Enseignant;
import com.example.enseignanat_service.repository.EnseignantRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EnseignantService {

    private final EnseignantRepository repository;

    public EnseignantService(EnseignantRepository repository) {
        this.repository = repository;
    }

    public Enseignant create(Enseignant e) {
        return repository.save(e);
    }

    public List<Enseignant> getAll() {
        return repository.findAll();
    }

    public Enseignant getById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Enseignant update(Long id, Enseignant e) {
        Enseignant existing = repository.findById(id).orElseThrow();
        existing.setNom(e.getNom());
        existing.setPrenom(e.getPrenom());
        existing.setCne(e.getCne());
        existing.setEmail(e.getEmail());
        existing.setThematique(e.getThematique());
        return repository.save(existing);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }

    // Stats: can be updated later by counting chercheurs & projects
    public long count() {
        return repository.count();
    }
}
