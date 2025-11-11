package com.example.enseignanat_service.mapper;


import com.example.enseignanat_service.dto.EnseignantDTO;
import com.example.enseignanat_service.entities.Enseignant;

public class EnseignantMapper {

    public static EnseignantDTO toDTO(Enseignant e) {
        EnseignantDTO dto = new EnseignantDTO();
        dto.setId(e.getId());
        dto.setNom(e.getNom());
        dto.setPrenom(e.getPrenom());
        dto.setCne(e.getCne());
        dto.setEmail(e.getEmail());
        dto.setThematique(e.getThematique());
        return dto;
    }

    public static Enseignant toEntity(EnseignantDTO dto) {
        Enseignant e = new Enseignant();
        e.setId(dto.getId());
        e.setNom(dto.getNom());
        e.setPrenom(dto.getPrenom());
        e.setCne(dto.getCne());
        e.setEmail(dto.getEmail());
        e.setThematique(dto.getThematique());
        return e;
    }
}

