package com.example.chercheur_service.mapper;

import com.example.chercheur_service.dto.ChercheurDTO;
import com.example.chercheur_service.entities.Chercheur;

public class ChercheurMapper {
    public static ChercheurDTO toDTO(Chercheur c) {
        ChercheurDTO dto = new ChercheurDTO();
        dto.setId(c.getId());
        dto.setNom(c.getNom());
        dto.setEmail(c.getEmail());
        dto.setPassword(c.getPassword());
        dto.setRole(c.getRole());
        dto.setEnseignantId(c.getEnseignantId());
        return dto;
    }

    public static Chercheur toEntity(ChercheurDTO dto) {
        Chercheur c = new Chercheur();
        c.setId(dto.getId());
        c.setNom(dto.getNom());
        c.setEmail(dto.getEmail());
        c.setPassword(dto.getPassword());
        c.setRole(dto.getRole());
        c.setEnseignantId(dto.getEnseignantId());
        return c;
    }
}

