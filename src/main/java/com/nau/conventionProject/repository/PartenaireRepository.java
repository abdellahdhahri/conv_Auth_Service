package com.nau.conventionProject.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nau.conventionProject.models.Partenaire;

@Repository
public interface PartenaireRepository extends JpaRepository<Partenaire, Long> {
}
