package com.example.projet_service.dto;

public class ProjetDTO {
    private Long id;
    private String titre;
    private String description;
    private Long chercheurId;
    private Long enseignantId;

    // getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitre() { return titre; }
    public void setTitre(String titre) { this.titre = titre; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Long getChercheurId() { return chercheurId; }
    public void setChercheurId(Long chercheurId) { this.chercheurId = chercheurId; }

    public Long getEnseignantId() { return enseignantId; }
    public void setEnseignantId(Long enseignantId) { this.enseignantId = enseignantId; }
}
