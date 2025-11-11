package com.example.enseignanat_service.web;

import com.example.enseignanat_service.dto.EnseignantDTO;
import com.example.enseignanat_service.entities.Enseignant;
import com.example.enseignanat_service.mapper.EnseignantMapper;
import com.example.enseignanat_service.service.EnseignantService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/Enseignants")
public class Api {
    private final EnseignantService service;

    public Api(EnseignantService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<EnseignantDTO> create(@RequestBody EnseignantDTO dto) {
        Enseignant saved = service.create(EnseignantMapper.toEntity(dto));
        return ResponseEntity.ok(EnseignantMapper.toDTO(saved));
    }

    @GetMapping
    public ResponseEntity<List<EnseignantDTO>> getAll() {
        List<EnseignantDTO> list = service.getAll()
                .stream()
                .map(EnseignantMapper::toDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<EnseignantDTO> getById(@PathVariable Long id) {
        Enseignant e = service.getById(id);
        return e != null ? ResponseEntity.ok(EnseignantMapper.toDTO(e))
                : ResponseEntity.notFound().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<EnseignantDTO> update(@PathVariable Long id, @RequestBody EnseignantDTO dto) {
        Enseignant updated = service.update(id, EnseignantMapper.toEntity(dto));
        return ResponseEntity.ok(EnseignantMapper.toDTO(updated));
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
