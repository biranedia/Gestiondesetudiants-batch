package com.gestiondesetudiants_batch.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.gestiondesetudiants_batch.entity.Etudiant;

public interface EtudiantRepository extends JpaRepository<Etudiant, String> {
}