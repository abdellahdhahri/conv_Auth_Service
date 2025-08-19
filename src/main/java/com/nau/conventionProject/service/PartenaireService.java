package com.nau.conventionProject.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nau.conventionProject.models.Partenaire;
import com.nau.conventionProject.repository.PartenaireRepository;

import java.util.List;
import java.util.Optional;

@Service
public class PartenaireService {

    @Autowired
    private PartenaireRepository partenaireRepository;

    public List<Partenaire> findAll() {
        return partenaireRepository.findAll();
    }

    public Optional<Partenaire> findById(Long id) {
        return partenaireRepository.findById(id);
    }

    public Partenaire save(Partenaire partenaire) {
        return partenaireRepository.save(partenaire);
    }

    public void deleteById(Long id) {
        partenaireRepository.deleteById(id);
    }

    public Partenaire update(Long id, Partenaire partenaireDetails) {
        Partenaire partenaire = partenaireRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Partenaire non trouvé avec id : " + id));
        
        partenaire.setNom(partenaireDetails.getNom());
        partenaire.setAdresse(partenaireDetails.getAdresse());
        partenaire.setResponsable(partenaireDetails.getResponsable());
        partenaire.setDateSignature(partenaireDetails.getDateSignature());
        partenaire.setDuree(partenaireDetails.getDuree());
        partenaire.setObservation(partenaireDetails.getObservation());

        return partenaireRepository.save(partenaire);
    }
}

