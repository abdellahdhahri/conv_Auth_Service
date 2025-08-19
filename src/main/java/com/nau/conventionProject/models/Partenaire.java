package com.nau.conventionProject.models;


import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class Partenaire {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;
    private String adresse;
    private String responsable;

    @Column(name = "date_signature")
    private LocalDate dateSignature;

    private Integer duree; // en mois ou années, selon votre besoin

    private String observation;

    // Constructeurs
    public Partenaire() {}

    public Partenaire(String nom, String adresse, String responsable, LocalDate dateSignature, Integer duree, String observation) {
        this.nom = nom;
        this.adresse = adresse;
        this.responsable = responsable;
        this.dateSignature = dateSignature;
        this.duree = duree;
        this.observation = observation;
    }

    // Getters & Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public String getResponsable() {
        return responsable;
    }

    public void setResponsable(String responsable) {
        this.responsable = responsable;
    }

    public LocalDate getDateSignature() {
        return dateSignature;
    }

    public void setDateSignature(LocalDate dateSignature) {
        this.dateSignature = dateSignature;
    }

    public Integer getDuree() {
        return duree;
    }

    public void setDuree(Integer duree) {
        this.duree = duree;
    }

    public String getObservation() {
        return observation;
    }

    public void setObservation(String observation) {
        this.observation = observation;
    }
}
