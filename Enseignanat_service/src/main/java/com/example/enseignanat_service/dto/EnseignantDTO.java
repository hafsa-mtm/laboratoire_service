package com.example.enseignanat_service.dto;

public class EnseignantDTO {
    private Long id;
    private String nom;
    private String prenom;
    private String cne;
    private String email;
    private String thematique;

    // getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }

    public String getCne() { return cne; }
    public void setCne(String cne) { this.cne = cne; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getThematique() { return thematique; }
    public void setThematique(String thematique) { this.thematique = thematique; }
}
