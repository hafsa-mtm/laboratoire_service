package com.example.projet_service.web;

import com.example.projet_service.entities.Projet;
import com.example.projet_service.service.ProjetService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Projets")
public class Api {


        private final ProjetService projetService;

        public Api(ProjetService projetService) {
            this.projetService = projetService;
        }

        // Create a new projet
        @PostMapping
        public ResponseEntity<Projet> add(@RequestBody Projet projet) {
            Projet p = projetService.Create_Projet(projet);
            return ResponseEntity.ok(p);
        }

        // Get all projets
        @GetMapping
        public ResponseEntity<List<Projet>> getAll() {
            return ResponseEntity.ok(projetService.GetALL_Projets());
        }

        // Get projet by id
        @GetMapping("/{id}")
        public ResponseEntity<Projet> getById(@PathVariable Long id) {
            Projet p = projetService.Get_ProjetById(id);
            return ResponseEntity.ok(p);
        }

        // Update projet
        @PutMapping("/{id}")
        public ResponseEntity<Projet> update(@PathVariable Long id, @RequestBody Projet projet) {
            return ResponseEntity.ok(projetService.Update_Projet(id, projet));
        }

        // Delete projet
        @DeleteMapping("/{id}")
        public void delete(@PathVariable Long id) {
            projetService.Delete_Projet(id);
        }

        // Get number of projets by chercheur
        @GetMapping("/Chercheur/{chercheurId}")
        public ResponseEntity<Long> nbProjetChercheur(@PathVariable Long chercheurId) {
            return ResponseEntity.ok(projetService.getNombreDeProjetParChercheur(chercheurId));
        }

        // Get number of projets by enseignant
        @GetMapping("/Enseignant/{enseignantId}")
        public ResponseEntity<Long> nbProjetEnseignant(@PathVariable Long enseignantId) {
            return ResponseEntity.ok(projetService.getNombreDeProjetParEnseignant(enseignantId));
        }
    }

