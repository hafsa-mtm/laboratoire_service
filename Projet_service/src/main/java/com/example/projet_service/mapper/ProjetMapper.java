package com.example.projet_service.mapper;

import com.example.projet_service.dto.ProjetDTO;
import com.example.projet_service.entities.Projet;

public class ProjetMapper {
    public static ProjetDTO toDTO(Projet p) {
        ProjetDTO dto = new ProjetDTO();
        dto.setId(p.getId());
        dto.setTitre(p.getTitre());
        dto.setDescription(p.getDescription());
        dto.setChercheurId(p.getChercheurId());
        dto.setEnseignantId(p.getEnseignantId());
        return dto;
    }

    public static Projet toEntity(ProjetDTO dto) {
        Projet p = new Projet();
        p.setId(dto.getId());
        p.setTitre(dto.getTitre());
        p.setDescription(dto.getDescription());
        p.setChercheurId(dto.getChercheurId());
        p.setEnseignantId(dto.getEnseignantId());
        return p;
    }
}
