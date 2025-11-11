package com.example.chercheur_service.dto;

public class ChercheurDTO {
        private Long id;
        private String nom;
        private String email;
        private String role;
        private String password;
        private Long enseignantId;
    // getters and setters
        public Long getId() { return id; }
        public void setId(Long id) { this.id = id; }

        public String getNom() { return nom; }
        public void setNom(String nom) { this.nom = nom; }

        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }

        public String getPassword() { return password; }
        public void setPassword(String password) { this.password = password; }
        public String getRole() { return role; }
        public void setRole(String role) { this.role = role; }

        public Long getEnseignantId() { return enseignantId; }
        public void setEnseignantId(Long enseignantId) { this.enseignantId = enseignantId; }
    }