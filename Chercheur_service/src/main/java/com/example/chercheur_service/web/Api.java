package com.example.chercheur_service.web;
import com.example.chercheur_service.dto.ChercheurDTO;
import com.example.chercheur_service.entities.Chercheur;
import com.example.chercheur_service.mapper.ChercheurMapper;
import com.example.chercheur_service.service.ChercheurService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;
@RestController
@RequestMapping("/Chercheurs")
public class Api {
            private final ChercheurService chercheurService;

            public Api(ChercheurService chercheurService) {
                this.chercheurService = chercheurService;
            }

            @PostMapping
            public ResponseEntity<ChercheurDTO> add(@RequestBody ChercheurDTO dto){
                Chercheur saved = chercheurService.Create_Chercheur(ChercheurMapper.toEntity(dto));
                return ResponseEntity.ok(ChercheurMapper.toDTO(saved));
            }

            @GetMapping
            public ResponseEntity<List<ChercheurDTO>> getAll(){
                List<ChercheurDTO> list = chercheurService.GetALL_Chercheur()
                        .stream()
                        .map(ChercheurMapper::toDTO)
                        .collect(Collectors.toList());
                return ResponseEntity.ok(list);
            }

            @GetMapping("/{id}")
            public ResponseEntity<ChercheurDTO> getById(@PathVariable Long id){
                Chercheur c = chercheurService.Get_ChercheurById(id);
                return c != null ? ResponseEntity.ok(ChercheurMapper.toDTO(c))
                        : ResponseEntity.notFound().build();
            }

            @PutMapping("/{id}")
            public ResponseEntity<ChercheurDTO> update(@PathVariable Long id, @RequestBody ChercheurDTO dto){
                Chercheur updated = chercheurService.Update_Chercheur(id, ChercheurMapper.toEntity(dto));
                return ResponseEntity.ok(ChercheurMapper.toDTO(updated));
            }

            @DeleteMapping("/{id}")
            public void delete(@PathVariable Long id){
                chercheurService.Delete_Chercheur(id);
            }

            @GetMapping("/Enseignant/{id}")
            public ResponseEntity<Long> countByEnseignant(@PathVariable Long id){
                return ResponseEntity.ok(chercheurService.getNombreDeChercheurParEnseignant(id));
            }
        }


